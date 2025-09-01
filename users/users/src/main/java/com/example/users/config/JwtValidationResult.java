package com.example.users.config;



public class JwtValidationResult {

    private boolean isValid;
    private String role;

    public JwtValidationResult(boolean isValid, String role) {
        this.isValid = isValid;
        this.role = role;
    }



    @Override
    public String toString() {
        return "JwtValidationResult{" +
                "isValid=" + isValid +
                ", role='" + role + '\'' +
                '}';
    }
}
