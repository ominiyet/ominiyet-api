package com.ominiyet.system.service.impl.auth;

import com.ominiyet.system.service.auth.MailService;
import com.ominiyet.system.util.EmailTemplateUtil;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class MailServiceImpl implements MailService {

    private final JavaMailSender mailSender;

    @Value("${app.mail.from:noreply@ominiyet.com}")
    private String fromAddress;

    @Value("${app.mail.from-name:Ominiyet Villa}")
    private String fromName;

    @Override
    @Async("mailExecutor")
    public void sendEmailVerificationOtp(String toEmail, String firstName, String otp) {
        String subject = "Verify your Ominiyet Villa account";
        String body = String.format(
                "Hi %s,\n\n" +
                "Your Ominiyet Villa email verification code is:\n\n" +
                "  <strong>%s</strong>\n\n" +
                "This code expires in 5 minutes. Do not share it with anyone.\n\n" +
                "If you didn't create an account, you can safely ignore this email.\n\n",
                firstName != null ? firstName : "there", otp
        );
        send(toEmail, subject, body);
    }

    @Override
    @Async("mailExecutor")
    public void sendPasswordResetOtp(String toEmail, String firstName, String otp) {
        String subject = "Reset your Ominiyet Villa password";
        String body = String.format(
                "Hi %s,\n\n" +
                "Your password reset code is:\n\n" +
                "  <strong>%s</strong>\n\n" +
                "This code expires in 10 minutes. Do not share it with anyone.\n\n" +
                "If you didn't request a password reset, please ignore this email — " +
                "your password will remain unchanged.\n\n",
                firstName != null ? firstName : "there", otp
        );
        send(toEmail, subject, body);
    }

    @Override
    @Async("mailExecutor")
    public void sendNotification(String toEmail, String subject, String body) {
        send(toEmail, subject, body);
    }

    private void send(String to, String subject, String body) {
        try {
            String htmlContent = formatBodyToHtml(body);
            String finalHtml = EmailTemplateUtil.getTemplate()
                    .replace("{{SUBJECT}}", subject)
                    .replace("{{CONTENT}}", htmlContent);

            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setFrom(fromName + " <" + fromAddress + ">");
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(finalHtml, true);

            mailSender.send(message);
            log.info("Mail sent to {}", to);
        } catch (Exception e) {
            log.error("Failed to send mail to {}: {}", to, e.getMessage());
        }
    }

    private String formatBodyToHtml(String body) {
        if (body == null) return "";
        if (body.trim().startsWith("<") && body.trim().endsWith(">")) {
            return body;
        }

        String[] paragraphs = body.split("(\\r?\\n){2,}");
        StringBuilder sb = new StringBuilder();
        for (String p : paragraphs) {
            if (p.trim().isEmpty()) continue;
            String formattedP = p.replaceAll("\\r?\\n", "<br>");
            sb.append("<p>").append(formattedP).append("</p>");
        }
        return sb.toString();
    }
}
