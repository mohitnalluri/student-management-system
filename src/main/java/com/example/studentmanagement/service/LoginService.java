package com.example.studentmanagement.service;

import org.springframework.stereotype.Service;
@Service
public class LoginService {
    public boolean authenticate(String username, String password) {

        return "admin".equals(username) && "password".equals(password);
    }
}