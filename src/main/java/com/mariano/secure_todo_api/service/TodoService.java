package com.mariano.secure_todo_api.service;

import com.mariano.secure_todo_api.repository.TodoRepository;
import com.mariano.secure_todo_api.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class TodoService {
    private final TodoRepository todoRepository;
    private final UserRepository userRepository;

}
