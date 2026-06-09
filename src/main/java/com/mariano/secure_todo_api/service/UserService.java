package com.mariano.secure_todo_api.service;

import com.mariano.secure_todo_api.dto.LoginRequestDTO;
import com.mariano.secure_todo_api.dto.LoginResponseDTO;
import com.mariano.secure_todo_api.dto.RegisterRequestDTO;
import com.mariano.secure_todo_api.dto.RegisterResponseDTO;
import com.mariano.secure_todo_api.model.User;
import com.mariano.secure_todo_api.repository.UserRepository;
import com.mariano.secure_todo_api.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;


    public RegisterResponseDTO saveUser(RegisterRequestDTO request){

        Optional<User> foundUser = userRepository.findByEmail(request.email());

        if (foundUser.isPresent()) {
            throw new RuntimeException("Email already exists");
        }
        User user = User.builder()
                .name(request.name())
                .email(request.email())
                .password(passwordEncoder.encode(request.password()))
                .build();
        User savedUser = userRepository.save(user);

        return RegisterResponseDTO.fromEntity(savedUser);
    }

    public LoginResponseDTO login(LoginRequestDTO request) {
        User user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        if (!passwordEncoder.matches(request.password(), user.getPassword())) {
            throw new RuntimeException("Password incorrecta");
        }

        String token = jwtUtil.generateToken(user.getEmail());
        return new LoginResponseDTO(token);
    }
}