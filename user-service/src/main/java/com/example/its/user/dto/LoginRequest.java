package com.example.its.user.dto;

import com.example.its.user.dto.LoginRequest;

/**
 * Data transfer object containing user login credentials.
 */
public class LoginRequest {

    private String email;

    private String password;

    
    public LoginRequest() {
    }

    
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    
    public String getPassword() {
        return password;
    }

    
    public void setPassword(String password) {
        this.password = password;
    }
}
