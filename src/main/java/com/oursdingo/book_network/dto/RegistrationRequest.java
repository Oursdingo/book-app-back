package com.oursdingo.book_network.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RegistrationRequest {
    @NotEmpty(message = "First name is mandatory")
    @NotBlank(message = "First name is required")
   private String firstName;
    @NotEmpty(message = "Last name is mandatory")
    @NotBlank(message = "Last name is required")
   private String lastName;
    @Email(message = "Email is not well formatted --> should be like :sawadogosharif20@gmail.com")
    @NotBlank(message = "Email is required")
   private String email;
    @Size(min = 8, message = "Password must be at least 8 characters long")
    @NotBlank(message = "Password is required")
    @NotEmpty(message = "Password is mandatory")
   private String password;
}
