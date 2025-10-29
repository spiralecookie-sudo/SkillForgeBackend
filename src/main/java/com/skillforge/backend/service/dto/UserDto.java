package com.skillforge.backend.service.dto;

public record UserDto(
        Long id,
        String name,
        String email,
        String teamName
) {
}
