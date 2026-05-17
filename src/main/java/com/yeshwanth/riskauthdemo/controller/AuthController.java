package com.yeshwanth.riskauthdemo.controller;

import com.yeshwanth.riskauthdemo.generated.api.AuthApi;
import com.yeshwanth.riskauthdemo.generated.model.LoginRequest;
import com.yeshwanth.riskauthdemo.generated.model.LoginResponse;
import com.yeshwanth.riskauthdemo.service.LoginService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController implements AuthApi {

    private final LoginService loginService;

    public AuthController(LoginService loginService) {
        this.loginService = loginService;
    }

    @Override
    public ResponseEntity<LoginResponse> login(LoginRequest loginRequest) {
        LoginResponse response = loginService.login(loginRequest);
        return ResponseEntity.ok(response);
    }
}