package com.example.projet_java_5.Unit_Test;

import com.example.projet_java_5.DTO.Users.UserRequestDTO;
import com.example.projet_java_5.DTO.Users.UserResponseDTO;
import com.example.projet_java_5.Exceptions.ResourceNotFoundException;
import com.example.projet_java_5.Mappers.UserMapper;
import com.example.projet_java_5.Repositories.UserRepo;
import com.example.projet_java_5.Services.UserService;
import com.example.projet_java_5.entites.User;
import com.example.projet_java_5.enums.Role;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;


@ExtendWith(MockitoExtension.class)
public class UserServiceTest {
    @Mock
    private UserRepo userRepo;

    @InjectMocks
    private UserService service;

    @Mock
    private PasswordEncoder passwordEncoder;
    @Test
    void testFindById() throws ResourceNotFoundException {
        // Arrange
        User user = new User("ribal", "ribal@gmail.com", Role.ADMIN);
        user.setPassword("Tester");
        user.setEnabled(true);
        when(userRepo.findById(1L)).thenReturn(Optional.of(user));


        UserResponseDTO result = service.getById(1L);

        assertNotNull(result);
        assertEquals("ribal", result.getUsername());
        verify(userRepo).findById(1L);
    }

    @Test
    void testCreateUser() {
        // Arrange
        UserRequestDTO user = new UserRequestDTO();
        user.setUsername("Ribal");
        user.setEmail("ribal@gmail.com");
        user.setRole(Role.ADMIN);
        user.setPassword("Tester");



        when(userRepo.save(any(User.class))).thenReturn(UserMapper.toEntity(user));


        UserResponseDTO result = service.create(user);

        assertNotNull(result);
        assertEquals("Ribal", result.getUsername());
        assertEquals(Role.ADMIN,result.getRole());
        verify(userRepo).save(any(User.class));
    }
}
