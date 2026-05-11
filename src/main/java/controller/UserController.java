package com.example.rapido.controller;

import com.example.rapido.dto.UserProfileDTO;
import com.example.rapido.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/profile")
    public UserProfileDTO getProfile(
            @RequestParam String email
    ) {
        return userService.getProfile(email);
    }

    @PutMapping("/profile")
    public String updateProfile(
            @RequestParam String email,
            @RequestBody UserProfileDTO dto
    ) {

        userService.updateProfile(email, dto);

        return "Profile Updated Successfully";
    }

    @PostMapping("/create")
    public String createUser(
            @RequestBody UserProfileDTO dto
    ) {

        userService.createUser(dto);

        return "User Created Successfully";
    }

    @DeleteMapping("/delete")
    public String deleteUser(
            @RequestParam String email
    ) {

        userService.deleteUser(email);

        return "User Deleted Successfully";
    }
}