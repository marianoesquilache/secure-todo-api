package com.mariano.secure_todo_api.service;

import com.mariano.secure_todo_api.dto.TodoRequestDTO;
import com.mariano.secure_todo_api.dto.TodoResponseDTO;
import com.mariano.secure_todo_api.model.Todo;
import com.mariano.secure_todo_api.model.User;
import com.mariano.secure_todo_api.repository.TodoRepository;
import com.mariano.secure_todo_api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TodoService {
    private final TodoRepository todoRepository;
    private final UserRepository userRepository;

    public TodoResponseDTO createTodo(Long userId, TodoRequestDTO todoRequest) {
        // Buscamos al usuario dueño del To-Do
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        Todo newTodo = new Todo();
        newTodo.setTitle(todoRequest.title());
        newTodo.setDescription(todoRequest.description());
        newTodo.setUser(user);
        Todo savedTodo = todoRepository.save(newTodo);
        return new TodoResponseDTO(savedTodo.getId(),
                savedTodo.getTitle(),
                savedTodo.getDescription(),
                savedTodo.getUser().getId());
    }

    public List<TodoResponseDTO> getAllTodos(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        return todoRepository.findByUserId(user.getId())
                .stream()
                .map(todo -> new TodoResponseDTO(
                        todo.getId(),
                        todo.getTitle(),
                        todo.getDescription(),
                        todo.getUser().getId()
                ))
                .toList();
    }
    // --- ACTUALIZAR TAREA ---
    public TodoResponseDTO updateTodo(Long id, TodoRequestDTO todoRequest, String email) {
        Todo existingTodo = todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada con ID: " + id));

        if (!existingTodo.getUser().getEmail().equals(email)) {
            throw new RuntimeException("No tenés permiso para modificar esta tarea");
        }

        existingTodo.setTitle(todoRequest.title());
        existingTodo.setDescription(todoRequest.description());

        Todo savedTodo = todoRepository.save(existingTodo);
        return new TodoResponseDTO(
                savedTodo.getId(),
                savedTodo.getTitle(),
                savedTodo.getDescription(),
                savedTodo.getUser().getId()
        );
    }

    public void deleteTodo(Long id, String email) {
        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada con ID: " + id));

        if (!todo.getUser().getEmail().equals(email)) {
            throw new RuntimeException("No tenés permiso para borrar esta tarea");
        }

        todoRepository.deleteById(id);
    }

}
