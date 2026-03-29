package com.test.jwt_auth.model;

import lombok.Data;

@Data
public class LoginRequest {
    private String username;
    private String password;
}