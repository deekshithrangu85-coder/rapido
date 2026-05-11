package com.example.rapido.service;

import com.example.rapido.dto.UserProfileDTO;

public interface UserService {

    UserProfileDTO getProfile(String email);

    void updateProfile(String email, UserProfileDTO dto);

    void createUser(UserProfileDTO dto);

    void deleteUser(String email);
}