package com.example.projet_java_5.Mappers;

import com.example.projet_java_5.DTO.Users.UserResponseDTO;
import com.example.projet_java_5.DTO.Users.UserRequestDTO;
import com.example.projet_java_5.entites.User;


public class UserMapper {


    public static User toEntity(UserRequestDTO dto) {
        if (dto == null) return null;
        return new User(dto.getUsername(), dto.getEmail(), dto.getRole());
    }


    public static UserResponseDTO toDTO(User user) {
        if (user == null) return null;
        UserResponseDTO dto = new UserResponseDTO();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole());
        dto.setEnabled(user.isEnabled());
        return dto;
    }
}