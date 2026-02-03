package com.taskmanagement.demo.controller;

import com.taskmanagement.demo.dto.UserRequestDTO;
import com.taskmanagement.demo.dto.UserResponseDTO;
import com.taskmanagement.demo.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "User API", description = "User management operations")
@RestController
@RequestMapping("/api/user")
public class UserController {

    private final UserService userService;


    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/create")
    public ResponseEntity<UserResponseDTO> CreateUser(@Valid @RequestBody UserRequestDTO dto){
        UserResponseDTO response = userService.createUser(dto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }


    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO>  getUser(@PathVariable Long id){
        return ResponseEntity.ok(userService.getUserById(id));
    }

}
