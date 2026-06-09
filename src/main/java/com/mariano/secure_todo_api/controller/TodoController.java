package com.mariano.secure_todo_api.controller;

import com.mariano.secure_todo_api.dto.TodoRequestDTO;
import com.mariano.secure_todo_api.dto.TodoResponseDTO;
import com.mariano.secure_todo_api.model.Todo;
import com.mariano.secure_todo_api.service.TodoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/todos")
@RequiredArgsConstructor
public class TodoController {

    private final TodoService todoService;

    @PostMapping("/user/{userId}")
    public ResponseEntity<TodoResponseDTO> createTodo(@PathVariable Long userId, @RequestBody TodoRequestDTO todoRequest) {
        try {
            TodoResponseDTO response = todoService.createTodo(userId,todoRequest);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch(RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @GetMapping
    public ResponseEntity<List<TodoResponseDTO>> getAllTodos(Authentication authentication) {
        String email = authentication.getName();
        List<TodoResponseDTO> lista = todoService.getAllTodos(email);
        return ResponseEntity.ok(lista);
    }
    // --- ENDPOINT PARA ACTUALIZAR (PUT) ---

    @PutMapping("/{id}")
    public ResponseEntity<TodoResponseDTO> updateTodo(
            @PathVariable Long id,
            @RequestBody TodoRequestDTO todoRequest,
            Authentication authentication) {
        try {
            String email = authentication.getName();
            TodoResponseDTO response = todoService.updateTodo(id, todoRequest, email);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    // --- ENDPOINT PARA BORRAR (DELETE) ---
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTodo(@PathVariable Long id, Authentication authentication) {
        try {
            String email = authentication.getName();
            todoService.deleteTodo(id, email);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}
