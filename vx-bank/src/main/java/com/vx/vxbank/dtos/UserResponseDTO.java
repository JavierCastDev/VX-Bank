package com.vx.vxbank.dtos;

import java.util.UUID;

public record UserResponseDTO(
        UUID id,
        String email,
        String firstName,
        String lastName,
        String phone
) {
}
