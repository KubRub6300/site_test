package com.wushu.wushu.service.secutiry;

import com.wushu.wushu.entity.common.User;
import com.wushu.wushu.entity.security.RefreshToken;
import com.wushu.wushu.repo.security.RefreshTokenRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {

    private final RefreshTokenRepo refreshTokenRepo;

    // Создать или обновить Refresh Token для пользователя
    public void createRefreshToken(User user, String token, long durationSeconds) {
        // Удаляем старый токен, если есть
        refreshTokenRepo.findByUserId(user.getId()).ifPresent(refreshTokenRepo::delete);

        RefreshToken refreshToken = RefreshToken.builder()
                .user(user)
                .token(token)
                .expiryDate(Instant.now().plusSeconds(durationSeconds))
                .revoked(false)
                .build();
        refreshTokenRepo.save(refreshToken);
    }

    // Проверить валидность Refresh Token
    public RefreshToken validateToken(String token) {
        return refreshTokenRepo.findByToken(token)
                .filter(rt -> !rt.isRevoked())
                .filter(rt -> rt.getExpiryDate().isAfter(Instant.now()))
                .orElseThrow(() -> new RuntimeException("Refresh token invalid or expired"));
    }

    // Отозвать токен по строке (используется при logout)
    public void revokeToken(String token) {
        RefreshToken rt = refreshTokenRepo.findByToken(token)
                .orElseThrow(() -> new RuntimeException("Refresh token not found"));
        rt.setRevoked(true);
        refreshTokenRepo.save(rt);
    }

    // Отозвать все токены пользователя (опционально, если нужно при смене пароля)
    public void revokeTokenByUserId(Integer userId) {
        refreshTokenRepo.findByUserId(userId).ifPresent(rt -> {
            rt.setRevoked(true);
            refreshTokenRepo.save(rt);
        });
    }
}