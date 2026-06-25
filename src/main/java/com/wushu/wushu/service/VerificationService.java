package com.wushu.wushu.service;


import com.wushu.wushu.entity.common.User;
import com.wushu.wushu.entity.common.VerificationToken;
import com.wushu.wushu.repo.common.UserRepo;
import com.wushu.wushu.repo.common.VerificationTokenRepo;
import com.wushu.wushu.service.common.EmailService;
import jakarta.mail.MessagingException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class VerificationService {

    private final VerificationTokenRepo tokenRepo;
    private final UserRepo userRepo;
    private final EmailService emailService;

    private static final int CODE_LENGTH = 6;
    private static final long EXPIRATION_MINUTES = 15;

    @Transactional
    public void createVerification(User user) throws MessagingException {
        // Удаляем старые неиспользованные токены
        tokenRepo.findByUserIdAndUsedFalse(user.getId())
                .ifPresent(tokenRepo::delete);

        String code = generateCode();
        VerificationToken token = new VerificationToken(user, code);
        tokenRepo.save(token);

        // Отправляем письмо
        emailService.sendVerificationEmail(user.getEmail(), code);
    }

    @Transactional
    public boolean verify(String email, String code) {
        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        VerificationToken token = tokenRepo.findByTokenAndUsedFalse(code)
                .orElseThrow(() -> new RuntimeException("Invalid or expired code"));

        // Проверяем, что код принадлежит этому пользователю
        if (!token.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Code does not match user");
        }

        if (token.getExpiryDate().isBefore(OffsetDateTime.now())) {
            throw new RuntimeException("Code expired");
        }

        // Отмечаем токен использованным и подтверждаем пользователя
        token.setUsed(true);
        tokenRepo.save(token);

        user.setEmailVerified(true);
        userRepo.save(user);

        return true;
    }

    private String generateCode() {
        Random random = new Random();
        int code = 100000 + random.nextInt(900000);
        return String.valueOf(code);
    }
}