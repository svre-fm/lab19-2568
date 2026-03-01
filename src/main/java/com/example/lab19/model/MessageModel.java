package com.example.lab19.model;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class MessageModel {
    private UUID messageID;
    private UserModel user;
    private String message;
    private boolean deleted;

    public MessageModel(UUID messageID, UserModel user, String message) {
        this.messageID = messageID;
        this.user = user;
        this.message = message;
        this.deleted = false;
    }
}


