package com.example.lab19.respository;

import com.example.lab19.model.UserModel;

import java.util.List;
import java.util.UUID;

public interface UserRepository {
    UUID addUser(String username0);
    UserModel getUserByID(UUID id);
    void removeUser(UUID id);
    int getUserCount();
    void increaseUserCount();
    void decreaseUserCount();
    List<UserModel> getAllUsers();
    void setTypingUser(UUID id,boolean typing);
    List<UserModel> getTypingUsers();
}
