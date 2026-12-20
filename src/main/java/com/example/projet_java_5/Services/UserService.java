package com.example.projet_java_5.Services;

import com.example.projet_java_5.DTO.Users.UserRequestDTO;
import com.example.projet_java_5.DTO.Users.UserResponseDTO;
import com.example.projet_java_5.Exceptions.ResourceNotFoundException;
import com.example.projet_java_5.Mappers.UserMapper;
import com.example.projet_java_5.Repositories.UserRepo;
import com.example.projet_java_5.entites.User;
import org.jspecify.annotations.NullMarked;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService implements UserDetailsService {

    private final UserRepo repo;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepo repo, PasswordEncoder passwordEncoder) {
        this.repo = repo;
        this.passwordEncoder = passwordEncoder;
    }

    public List<UserResponseDTO> getUsers() {
        return repo.findAll().stream().map(UserMapper::toDTO).toList();
    }

    public UserResponseDTO getById(Long id) throws ResourceNotFoundException {
        User user = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur non trouvé : " + id));
        return UserMapper.toDTO(user);
    }

    public UserResponseDTO create(UserRequestDTO dto) {
        if (repo.existsByUsername(dto.getUsername())) {
            throw new IllegalArgumentException("Nom d'utilisateur déjà utilisé : " + dto.getUsername());
        }
        if (repo.existsByEmail(dto.getEmail())) {
            throw new IllegalArgumentException("Email déjà utilisé : " + dto.getEmail());
        }
        User user = UserMapper.toEntity(dto);
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        return UserMapper.toDTO(repo.save(user));
    }

    public UserResponseDTO update(Long id, UserRequestDTO dto) throws ResourceNotFoundException {
        User user = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur non trouvé : " + id));

        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setRole(dto.getRole());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        return UserMapper.toDTO(repo.save(user));
    }

    public void delete(Long id) throws ResourceNotFoundException {
        if (!repo.existsById(id)) {
            throw new ResourceNotFoundException("Utilisateur non trouvé : " + id);
        }
        repo.deleteById(id);
    }

    @NullMarked()
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = repo.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException("Utilisateur introuvable"));
        return org.springframework.security.core.userdetails.User.withUsername(user.getUsername())
                .password(user.getPassword())
                .roles(user.getRole().name())
                .disabled(!user.isEnabled())
                .build();
    }
}