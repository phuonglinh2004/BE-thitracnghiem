package com.example.bethitracnghiem.dto;

import lombok.Data;
import java.util.List;

@Data
public class AuthResponse {
    private String accessToken;
    private String tokenType = "Bearer";
    private Integer id;
    private String username;
    private String email;
    private List<String> roles;

    public AuthResponse(String accessToken, Integer id, String username, String email, List<String> roles) {
        this.accessToken = accessToken;
        this.id = id;
        this.username = username;
        this.email = email;
        this.roles = roles;
    }
}