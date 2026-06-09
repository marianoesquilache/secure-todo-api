package com.mariano.secure_todo_api.dto;

public record TodoResponseDTO(Long id, String title, String description, Long userId) {
}
