package com.sys.eainshar.auth;

import com.sys.eainshar.user.User;

import java.util.UUID;

public record AuthResponseDTO(
        String token,
        UUID userId,
        String fullName,
        User.Role role
) {
}
