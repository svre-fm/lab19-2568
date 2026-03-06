package com.example.lab19.respository;

import com.example.lab19.model.UserModel;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class MyUserRepository implements UserRepository {
    private Map<UUID, UserModel> users = new HashMap<>();
    private Map<UUID, UserModel> typingUsers = new HashMap<>();
    private int userCount;

    @Override
    public UUID addUser(String username) {
        UserModel userModel = new UserModel(UUID.randomUUID(), username,true);
        users.put(userModel.getUserID(), userModel);
        return userModel.getUserID();
    }

    @Override
    public UserModel getUserByID(UUID id) {
        return users.get(id);
    }

    @Override
    public void removeUser(UUID id) {
        UserModel userModel = users.get(id);
        userModel.setOnline(false);
    }

    @Override
    public int getUserCount() {
        return userCount;
    }

    @Override
    public void increaseUserCount() {
        userCount++;
    }

    @Override
    public void decreaseUserCount() {
        userCount--;
    }

    @Override
    public List<UserModel> getAllUsers() {
        return new ArrayList<UserModel>(users.values());
    }

    @Override
    public void setTypingUser(UUID id, boolean typing) {
        if(typing) {
            typingUsers.put(id, users.get(id));
        }else{
            typingUsers.remove(id);
        }
    }

    @Override
    public List<UserModel> getTypingUsers() {
        return new ArrayList<>(typingUsers.values());
    }
}
