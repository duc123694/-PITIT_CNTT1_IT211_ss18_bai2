package com.btvn.bai2.service;

import com.btvn.bai2.dto.AuthResponse;
import com.btvn.bai2.dto.LoginRequest;
import com.btvn.bai2.entity.User;

public interface AuthService {
    String register(User user);
    AuthResponse login(LoginRequest request);

}
