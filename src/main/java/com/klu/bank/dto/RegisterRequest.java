package com.klu.bank.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class RegisterRequest {
    private String name;
    private String email;
    private String password;

    // ✅ Map camelCase OR snake_case (both will work)
    @JsonProperty("confirmPassword")
    private String confirmPassword;

    // Getters & Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getConfirmPassword() { return confirmPassword; }
    public void setConfirmPassword(String confirmPassword) { this.confirmPassword = confirmPassword; }
}
