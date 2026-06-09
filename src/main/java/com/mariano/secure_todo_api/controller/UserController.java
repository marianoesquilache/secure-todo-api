package com.mariano.secure_todo_api.controller;

import com.mariano.secure_todo_api.dto.LoginRequestDTO;
import com.mariano.secure_todo_api.dto.LoginResponseDTO;
import com.mariano.secure_todo_api.dto.RegisterRequestDTO;
import com.mariano.secure_todo_api.dto.RegisterResponseDTO;
import com.mariano.secure_todo_api.model.User;
import com.mariano.secure_todo_api.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping("users/register")
    public ResponseEntity<?> postUser(@RequestBody RegisterRequestDTO request) {
        try {
            RegisterResponseDTO response = userService.saveUser(request);

            URI location = ServletUriComponentsBuilder
                    .fromCurrentRequest()
                    .path("/{id}")
                    .buildAndExpand(response.id())
                    .toUri();

            return ResponseEntity.created(location).body(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }
    }

    @PostMapping("users/login")
    public ResponseEntity<?> login(@RequestBody LoginRequestDTO request) {
        try {
            LoginResponseDTO response = userService.login(request);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
        }
    }

}
