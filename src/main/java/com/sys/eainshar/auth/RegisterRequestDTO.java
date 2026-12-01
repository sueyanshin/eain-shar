package com.sys.eainshar.auth;

import com.sys.eainshar.user.User;
import jakarta.validation.constraints.*;

public record RegisterRequestDTO (
        @NotBlank String fullName,
        @NotBlank @Email String email,
        @NotBlank @Min(6) String password,
        String phoneNumber,
        @NotNull User.Role role
){
}
