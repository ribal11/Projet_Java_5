package com.example.projet_java_5.DTO.Auth;

public class AuthResponseDTO {
    private String token;

    public AuthResponseDTO(String token) { this.token = token; }

    public String getToken() { return token; }
}
