package com.mariano.secure_todo_api.controller;

import com.mariano.secure_todo_api.dto.TodoRequestDTO;
import com.mariano.secure_todo_api.dto.TodoResponseDTO;
import com.mariano.secure_todo_api.model.Todo;
import com.mariano.secure_todo_api.service.TodoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<List<Todo>> getAllTodos() {
        List<Todo> listaDeTareas = todoService.getAllTodos();
        return ResponseEntity.ok(listaDeTareas);
    }
    // --- ENDPOINT PARA ACTUALIZAR (PUT) ---
    @PutMapping("/{id}")
    public ResponseEntity<?> updateTodo(@PathVariable Long id, @RequestBody Todo todoDetails) {
        try {
            Todo tareaActualizada = todoService.updateTodo(id, todoDetails);
            return ResponseEntity.ok(tareaActualizada);
        } catch (RuntimeException e) {
            // Si le pasamos un ID que no existe, devolvemos un 404 Not Found
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    // --- ENDPOINT PARA BORRAR (DELETE) ---
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTodo(@PathVariable Long id) {
        try {
            todoService.deleteTodo(id);
            // 204 No Content es el standard cuando borramos algo con éxito y no hay nada que devolver
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
