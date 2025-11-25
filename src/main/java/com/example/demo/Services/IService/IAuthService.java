package com.example.demo.Services.IService;

import com.example.demo.Dto.Request.LoginRequest;
import com.example.demo.Dto.Request.RegisterRequest;

public interface IAuthService {
    String register(RegisterRequest request);
    String login(LoginRequest request);
}
