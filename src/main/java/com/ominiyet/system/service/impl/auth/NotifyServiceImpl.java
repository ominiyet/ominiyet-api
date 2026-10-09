package com.ominiyet.system.service.impl.auth;

import com.ominiyet.system.service.auth.NotifyService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotifyServiceImpl implements NotifyService {

    private static final String NOTIFY_API_URL = "https://app.notify.lk/api/v1/send";

    private final RestClient.Builder restClientBuilder;

    @Value("${app.notify.api-key:dummy_key}")
    private String apiKey;

    @Value("${app.notify.user-id:dummy_user}")
    private String userId;

    @Value("${app.notify.sender-id:NotifyDEMO}")
    private String senderId;

    @Value("${app.notify.enabled:false}")
    private boolean enabled;

    @Override
    @Async
    public void sendOtp(String toPhone, String otp) {
        if (!enabled) {
            log.warn("==================================================================");
            log.warn(" [SMS GATEWAY DISABLED] Notify.lk is disabled (app.notify.enabled=false)");
            log.warn(" >>> DEV / LOCAL OTP FOR {}: {} <<<", toPhone, otp);
            log.warn(" To receive real SMS on mobile phones, set app.notify.enabled=true and provide NOTIFY_API_KEY in .env");
            log.warn("==================================================================");
            return;
        }

        String message = "Your Ominiyet Villa verification code is: " + otp +
                ". It expires in 5 minutes. Do not share it.";

        try {
            RestClient client = restClientBuilder.build();

            String response = client.post()
                    .uri(NOTIFY_API_URL)
                    .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                    .body(buildFormBody(toPhone, message))
                    .retrieve()
                    .body(String.class);

            log.info("Notify SMS sent to {}: response={}", toPhone, response);
        } catch (Exception e) {
            log.error("Failed to send SMS to {}: {}", toPhone, e.getMessage());
        }
    }

    @Override
    @Async
    public void sendNotification(String toPhone, String message) {
        if (!enabled) {
            log.info("NotifyService disabled — would have sent notification to {}", toPhone);
            return;
        }

        try {
            RestClient client = restClientBuilder.build();

            String response = client.post()
                    .uri(NOTIFY_API_URL)
                    .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                    .body(buildFormBody(toPhone, message))
                    .retrieve()
                    .body(String.class);

            log.info("Notify SMS sent to {}: response={}", toPhone, response);
        } catch (Exception e) {
            log.error("Failed to send SMS to {}: {}", toPhone, e.getMessage());
        }
    }

    private String buildFormBody(String toPhone, String message) {
        String to = toPhone.startsWith("+") ? toPhone.substring(1) : toPhone;

        return "user_id=" + encode(userId)
                + "&api_key=" + encode(apiKey)
                + "&sender_id=" + encode(senderId)
                + "&to=" + encode(to)
                + "&message=" + encode(message);
    }

    private static String encode(String value) {
        try {
            return java.net.URLEncoder.encode(value, "UTF-8");
        } catch (Exception e) {
            return value;
        }
    }
}
