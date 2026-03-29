package com.test.jwt_auth.service;

import com.test.jwt_auth.reporsitory.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    public boolean validateUser(String username, String password) {
        return repo.findByUsername(username)
                .map(user -> user.getPassword().equals(password))
                .orElse(false);
    }
}
