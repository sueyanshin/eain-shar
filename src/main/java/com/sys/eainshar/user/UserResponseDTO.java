package com.sys.eainshar.user;

import java.util.UUID;

public record UserResponseDTO(
        UUID id,
        String fullName,
        String email,
        String phoneNumber,
        User.Role role

) {

}
