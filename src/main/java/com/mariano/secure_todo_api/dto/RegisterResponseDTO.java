package com.mariano.secure_todo_api.dto;

import com.mariano.secure_todo_api.model.User;

public record RegisterResponseDTO(Long id, String email) {
    public static RegisterResponseDTO fromEntity(User user) {
        return new RegisterResponseDTO(
                user.getId(),
                user.getEmail());
    }
}
