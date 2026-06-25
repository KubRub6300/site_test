package com.wushu.wushu.service.common.impl;

import com.wushu.wushu.dto.JwtResponse;
import com.wushu.wushu.dto.LoginRequest;
import com.wushu.wushu.dto.RefreshRequest;
import com.wushu.wushu.dto.common.RegisterRequest;
import com.wushu.wushu.dto.common.VerifyRequest;
import com.wushu.wushu.entity.common.User;
import com.wushu.wushu.entity.enums.Role;
import com.wushu.wushu.entity.security.RefreshToken;
import com.wushu.wushu.exception.BusinessException;
import com.wushu.wushu.exception.NotFoundException;
import com.wushu.wushu.repo.common.UserRepo;
import com.wushu.wushu.security.JwtUtils;
import com.wushu.wushu.service.VerificationService;
import com.wushu.wushu.service.common.AuthService;
import com.wushu.wushu.service.secutiry.RefreshTokenService;
import jakarta.mail.MessagingException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepo userRepo;

    private final PasswordEncoder passwordEncoder;

    private final VerificationService verificationService;

    private final AuthenticationManager authenticationManager;

    private final JwtUtils jwtUtils;

    private final RefreshTokenService refreshTokenService;

    @Override
    @Transactional
    public void register(RegisterRequest request) {
        if (userRepo.findByEmail(request.getEmail()).isPresent()) {
            throw new BusinessException("Email already in use");
        }

        // Создание пользователя
        User user = new User();
        user.setName(request.getName());
        user.setSurname(request.getSurname());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.STUDENT);       // по умолчанию STUDENT
        user.setAge(request.getAge());
        user.setPhone(request.getPhone());
        userRepo.save(user);

        // Генерация кода подтверждения
        try {
            verificationService.createVerification(user);
        } catch (MessagingException e) {
            throw new BusinessException("Send email exception", e);
        }
    }

    @Override
    @Transactional
    public void resendVerification(String email) {
        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new BusinessException("User not found", HttpStatus.NOT_FOUND, "ENTITY_NOT_FOUND"));
        if (user.isEmailVerified()) {
            throw new BusinessException("Email already verified");
        }
        try {
            verificationService.createVerification(user);
        } catch (MessagingException e) {
            throw new BusinessException("Send email exception", e);
        }
    }

    @Override
    @Transactional
    public JwtResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);

        User user = userRepo.findByEmail(request.getEmail())
                .orElseThrow(() -> new BusinessException("User not found", HttpStatus.NOT_FOUND, "ENTITY_NOT_FOUND"));

        String accessToken = jwtUtils.generateAccessToken(user.getEmail());
        String refreshToken = jwtUtils.generateRefreshToken(user.getEmail());

        // Сохраняем Refresh Token в БД (срок 7 дней)
        refreshTokenService.createRefreshToken(user, refreshToken, 7 * 24 * 60 * 60);

        return new JwtResponse(accessToken, refreshToken, user.getEmail(), user.getRole().name());
    }

    @Override
    @Transactional
    public JwtResponse refresh(RefreshRequest request) {
        if (request.getRefreshToken() == null) {
            throw new RuntimeException("Refresh token is required");
        }

        // Валидируем и получаем запись из БД
        RefreshToken storedToken = refreshTokenService.validateToken(request.getRefreshToken());
        User user = storedToken.getUser();

        // Генерируем новую пару токенов
        String newAccessToken = jwtUtils.generateAccessToken(user.getEmail());
        String newRefreshToken = jwtUtils.generateRefreshToken(user.getEmail());

        // Обновляем запись в БД (удаляем старый токен, создаём новый)
        refreshTokenService.createRefreshToken(user, newRefreshToken, 7 * 24 * 60 * 60);

        return new JwtResponse(newAccessToken, newRefreshToken, user.getEmail(), user.getRole().name());
    }

    @Override
    @Transactional
    public void logout(RefreshRequest request) {
        if (request.getRefreshToken() != null) {
            refreshTokenService.revokeToken(request.getRefreshToken());
        }
    }

    @Override
    public void verify(VerifyRequest request) {
        verificationService.verify(request.getEmail(), request.getCode());
    }
}
