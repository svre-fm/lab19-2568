package com.example.lab19.controller;

import com.example.lab19.dto.CreateUser;
import com.example.lab19.model.UserModel;
import com.example.lab19.respository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {
    private final UserRepository userRepository;

    @PostMapping("/add")
    public UUID addUser(@RequestBody CreateUser createUser) {
        return  userRepository.addUser(createUser.getUsername());
    }

    @GetMapping("/user-number")
    public int getUserNumber() {
        return userRepository.getUserCount();
    }

    @GetMapping("/user-list")
    public List<UserModel> getUserList() {return userRepository.getAllUsers();}

    @GetMapping("/typing")
    public List<UserModel> getTypingUsers() {return userRepository.getTypingUsers();}
}
