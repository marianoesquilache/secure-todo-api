package com.mariano.secure_todo_api.service;

import com.mariano.secure_todo_api.dto.RegisterRequestDTO;
import com.mariano.secure_todo_api.dto.RegisterResponseDTO;
import com.mariano.secure_todo_api.model.User;
import com.mariano.secure_todo_api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;


    public RegisterResponseDTO saveUser(RegisterRequestDTO request){

        Optional<User> foundUser = userRepository.findByEmail(request.email());

        if (foundUser.isPresent()) {
            throw new RuntimeException("Email already exists");
        }
        User user = User.builder()
                .name(request.name())
                .email(request.email())
                .password(request.password())
                .build();
        User savedUser = userRepository.save(user);

        return RegisterResponseDTO.fromEntity(savedUser);
    }
}