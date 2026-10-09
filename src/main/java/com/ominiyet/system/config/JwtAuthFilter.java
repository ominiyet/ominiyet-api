package com.ominiyet.system.config;

import com.ominiyet.system.entity.auth.UserSession;
import com.ominiyet.system.repository.auth.UserSessionRepository;
import com.ominiyet.system.util.JwtUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
@Slf4j
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;
    private final UserSessionRepository sessionRepository;

    @Override
    protected void doFilterInternal(
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain filterChain) throws ServletException, IOException {

        final String authHeader = request.getHeader("Authorization");

        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            final String token = authHeader.substring(7);

            if (jwtUtil.isValid(token)) {
                try {
                    var claims = jwtUtil.extractAllClaims(token);
                    String userId = claims.getSubject();

                    // ── Single-session enforcement ────────────────────────────────────────
                    String sessionIdStr = (String) claims.get("sessionId");
                    if (sessionIdStr != null) {
                        try {
                            UUID sessionId = UUID.fromString(sessionIdStr);
                            Optional<UserSession> sessionOpt = sessionRepository.findById(sessionId);

                            if (sessionOpt.isPresent()) {
                                UserSession session = sessionOpt.get();
                                if (session.isRevoked()) {
                                    if ("SESSION_REPLACED".equals(session.getRevokeReason())) {
                                        response.setStatus(HttpServletResponse.SC_CONFLICT); // 409
                                        response.setContentType("application/json");
                                        response.getWriter().write(
                                                "{\"status\":409," +
                                                "\"error\":\"SESSION_REPLACED\"," +
                                                "\"message\":\"Your account is now active on another device. " +
                                                "Please sign in again.\"}");
                                        return;
                                    }
                                    filterChain.doFilter(request, response);
                                    return;
                                }
                                if (session.isExpired()) {
                                    filterChain.doFilter(request, response);
                                    return;
                                }
                            }
                        } catch (IllegalArgumentException ignored) {
                            // Malformed sessionId — proceed
                        }
                    }

                    @SuppressWarnings("unchecked")
                    List<String> roles = (List<String>) claims.get("roles");

                    List<SimpleGrantedAuthority> authorities = roles == null
                            ? List.of()
                            : roles.stream()
                            .flatMap(r -> {
                                String clean = r.startsWith("ROLE_") ? r.substring(5) : r;
                                return java.util.stream.Stream.of(
                                        new SimpleGrantedAuthority("ROLE_" + clean),
                                        new SimpleGrantedAuthority(clean)
                                );
                            })
                            .distinct()
                            .toList();

                    var authToken = new UsernamePasswordAuthenticationToken(
                            userId, null, authorities);
                    authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                    SecurityContextHolder.getContext().setAuthentication(authToken);

                } catch (Exception e) {
                    log.debug("Error parsing JWT token: {}", e.getMessage());
                    SecurityContextHolder.clearContext();
                }
            } else {
                SecurityContextHolder.clearContext();
            }
        } else {
            SecurityContextHolder.clearContext();
        }

        filterChain.doFilter(request, response);
    }
}
