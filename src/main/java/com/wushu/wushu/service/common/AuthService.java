package com.wushu.wushu.service.common;

import com.wushu.wushu.dto.JwtResponse;
import com.wushu.wushu.dto.LoginRequest;
import com.wushu.wushu.dto.RefreshRequest;
import com.wushu.wushu.dto.common.RegisterRequest;
import com.wushu.wushu.dto.common.VerifyRequest;

public interface AuthService {

    void register(RegisterRequest request);

    void resendVerification(String email);

    JwtResponse login(LoginRequest request);

    JwtResponse refresh(RefreshRequest request);

    void logout(RefreshRequest request);

    void verify(VerifyRequest request);
}
