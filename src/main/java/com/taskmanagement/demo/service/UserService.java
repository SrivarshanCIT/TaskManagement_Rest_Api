package com.taskmanagement.demo.service;

import com.taskmanagement.demo.dto.UserRequestDTO;
import com.taskmanagement.demo.dto.UserResponseDTO;


public interface UserService {
    UserResponseDTO createUser(UserRequestDTO dto);
    UserResponseDTO getUserById(Long id);

}
