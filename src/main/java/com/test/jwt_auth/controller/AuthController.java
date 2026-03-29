package com.test.jwt_auth.controller;

import com.test.jwt_auth.model.LoginRequest;
import com.test.jwt_auth.security.JwtUtil;
import com.test.jwt_auth.service.UserService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class AuthController {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request,
                                   HttpServletResponse response) {

        String username = request.getUsername();
        String password = request.getPassword();

        if (!userService.validateUser(username, password)) {
            return ResponseEntity.status(401).body("Credenciales inválidas");
        }

        String token = jwtUtil.generateToken(username);

        // Cookie (para web)
        Cookie cookie = new Cookie("jwt", token);
        cookie.setHttpOnly(true);
        cookie.setPath("/");
        response.addCookie(cookie);

        // También lo mandamos en response (para mobile)
        return ResponseEntity.ok(Map.of("token", token));
    }

    @GetMapping("/profile")
    public ResponseEntity<?> profile(Authentication authentication) {
        String username = authentication.getName();

        return ResponseEntity.ok(Map.of(
                "username", username,
                "message", "Perfil obtenido correctamente"
        ));
    }
}
