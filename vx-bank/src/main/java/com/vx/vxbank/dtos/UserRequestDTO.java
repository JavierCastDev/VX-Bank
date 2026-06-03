    package com.vx.vxbank.dtos;

    public record UserRequestDTO(
            String email,
            String password,
            String firstName,
            String lastName,
            String phone
    ) {
    }
