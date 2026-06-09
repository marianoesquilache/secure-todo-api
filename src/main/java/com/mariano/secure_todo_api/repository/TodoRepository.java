package com.mariano.secure_todo_api.repository;

import com.mariano.secure_todo_api.model.Todo;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.domain.Pageable;

import java.util.List;

public interface TodoRepository extends JpaRepository<Todo, Long> {
    // Busca las tareas de un usuario específico y permite paginarlas
    Page<Todo> findByUser(Long userId, Pageable pageable);
    List<Todo> findByUserId(Long userId);
}