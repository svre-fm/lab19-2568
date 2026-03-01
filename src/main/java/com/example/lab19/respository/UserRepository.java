package com.example.lab19.respository;

import com.example.lab19.model.UserModel;

import java.util.UUID;

public interface UserRepository {
    UUID addUser(String username0);
    UserModel getUserByID(UUID id);
}
