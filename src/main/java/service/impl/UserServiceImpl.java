package com.example.rapido.service.impl;

import com.example.rapido.dto.UserProfileDTO;
import com.example.rapido.entity.User;
import com.example.rapido.repository.UserRepository;
import com.example.rapido.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public UserProfileDTO getProfile(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        UserProfileDTO dto = new UserProfileDTO();

        dto.setFullName(user.getFullName());
        dto.setEmail(user.getEmail());
        dto.setPhone(user.getPhone());
        dto.setProfileImage(user.getProfileImage());

        return dto;
    }

    @Override
    public void updateProfile(
            String email,
            UserProfileDTO dto
    ) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        user.setFullName(dto.getFullName());
        user.setPhone(dto.getPhone());
        user.setProfileImage(dto.getProfileImage());

        userRepository.save(user);
    }

    @Override
    public void createUser(UserProfileDTO dto) {

        User user = new User();

        user.setFullName(dto.getFullName());
        user.setEmail(dto.getEmail());
        user.setPhone(dto.getPhone());
        user.setProfileImage(dto.getProfileImage());

        userRepository.save(user);
    }

    @Override
    public void deleteUser(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        userRepository.delete(user);
    }
}