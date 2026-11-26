package com.supnum.examplatform.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterRequest {

    @NotBlank(message = "Username is required")
    @Size(min = 3, max = 64, message = "Username must be 3-64 characters")
    private String username;

    @NotBlank(message = "Full name is required")
    @Size(max = 128, message = "Full name must be at most 128 characters")
    private String fullName;

    @NotBlank(message = "Password is required")
    @Size(min = 6, max = 128, message = "Password must be 6-128 characters")
    private String password;

    private String role; // defaults to STUDENT if omitted
}
