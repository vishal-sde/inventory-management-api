package com.project.Inventorymanagement.service;

import com.project.Inventorymanagement.dto.request.LoginRequest;
import com.project.Inventorymanagement.dto.request.RegisterRequest;
import com.project.Inventorymanagement.dto.response.AuthResponse;

public interface AuthService {
    AuthResponse register(RegisterRequest request);
    AuthResponse login(LoginRequest request);
}
