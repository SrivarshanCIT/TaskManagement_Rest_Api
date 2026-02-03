package com.taskmanagement.demo.service.impl;

import com.taskmanagement.demo.dto.UserRequestDTO;
import com.taskmanagement.demo.dto.UserResponseDTO;
import com.taskmanagement.demo.entity.User;
import com.taskmanagement.demo.exception.ResourceNotFoundException;
import com.taskmanagement.demo.repository.UserRepository;
import com.taskmanagement.demo.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;


    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    @Override
    public UserResponseDTO createUser(UserRequestDTO dto) {
        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        User savedUser = userRepository.save(user);
        return maptoResponse(savedUser);
    }

    @Override
    public UserResponseDTO getUserById(Long id) {
       User user = userRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("User Not Found"));
       return maptoResponse(user);
    }


    private UserResponseDTO maptoResponse(User user){
        UserResponseDTO dto = new UserResponseDTO();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        return dto;
    }
}
