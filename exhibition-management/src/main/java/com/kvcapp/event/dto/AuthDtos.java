package com.kvcapp.event.dto;

public class AuthDtos {
    public static class RegisterUser {
        public String email;
        public String password;
        public String fullName;
        public String preferredLanguage;
    }
    public static class LoginUser {
        public String email;
        public String password;
    }
    public static class TokenResponse {
        public String token;
        public String userId;
        public String role;
        public TokenResponse(String token, String userId, String role) {
            this.token = token; this.userId = userId; this.role = role;
        }
    }
}
