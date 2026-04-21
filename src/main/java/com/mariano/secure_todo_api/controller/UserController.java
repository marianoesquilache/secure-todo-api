package com.mariano.secure_todo_api.controller;

import com.mariano.secure_todo_api.dto.RegisterRequestDTO;
import com.mariano.secure_todo_api.dto.RegisterResponseDTO;
import com.mariano.secure_todo_api.model.User;
import com.mariano.secure_todo_api.service.UserService;
import lombok.RequiredArgsConstructor;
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
    public ResponseEntity<?> postUser(@RequestBody RegisterRequestDTO request){

        RegisterResponseDTO response = userService.saveUser(request);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.id())
                .toUri();

        return ResponseEntity.created(location).body(response);
    }

}
