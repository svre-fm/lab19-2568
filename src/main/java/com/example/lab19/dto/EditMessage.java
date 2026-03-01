package com.example.lab19.dto;

import lombok.Data;
import java.util.UUID;

@Data
public class EditMessage {
    private UUID userID;
    private UUID messageID;
    private String newMessage;
}