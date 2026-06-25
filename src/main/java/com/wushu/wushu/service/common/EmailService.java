package com.wushu.wushu.service.common;

import jakarta.mail.MessagingException;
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
public class EmailService {

    private final JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromEmail;

    @Async
    public void sendVerificationEmail(String to, String code) throws MessagingException {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
            helper.setFrom(fromEmail);
            helper.setTo(to);
            helper.setSubject("Подтверждение email для сайта Федерации Ушу Алтайского Края");

            String htmlContent = buildVerificationEmailBody(code);
            helper.setText(htmlContent, true);

            mailSender.send(message);
            log.info("Verification email sent to {}", to);
        } catch (MessagingException e) {
            log.error("Failed to send verification email to {}: {}", to, e.getMessage());
            throw new RuntimeException("Failed to send verification email", e);
        }
    }

    private String buildVerificationEmailBody(String code) {
        return """
                <html>
                <body style="font-family: Arial, sans-serif;">
                <h2>Добро пожаловать в Wushu!</h2>
                <p>Для подтверждения вашего email-адреса введите следующий код:</p>
                <h1 style="color: #4CAF50;">%s</h1>
                <p>Код действителен в течение 15 минут.</p>
                <p>Если вы не регистрировались, проигнорируйте это письмо.</p>
                </body></html>
                """.formatted(code);
    }
}
