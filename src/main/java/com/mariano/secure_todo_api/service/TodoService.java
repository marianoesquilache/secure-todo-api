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
        return new TodoResponseDTO(savedTodo.getId(), savedTodo.getTitle(), savedTodo.getDescription(),savedTodo.getUser().getId());
    }

    public List<Todo> getAllTodos() {
        return todoRepository.findAll();
    }

    // --- ACTUALIZAR TAREA ---
    public Todo updateTodo(Long id, Todo todoDetails) {
        // 1. Buscamos la tarea por su ID. Si no existe, tiramos error.
        Todo todoExistente = todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada con ID: " + id));

        // 2. Actualizamos solo los datos que tenés: título y descripción
        todoExistente.setTitle(todoDetails.getTitle());
        todoExistente.setDescription(todoDetails.getDescription());

        // 3. Guardamos los cambios en la base de datos
        return todoRepository.save(todoExistente);
    }

    // --- BORRAR TAREA ---
    public void deleteTodo(Long id) {
        // 1. Verificamos si la tarea existe antes de intentar borrarla
        if (!todoRepository.existsById(id)) {
            throw new RuntimeException("No se puede borrar: Tarea no encontrada con ID: " + id);
        }

        // 2. Si existe, la eliminamos de la base de datos
        todoRepository.deleteById(id);
    }

}
