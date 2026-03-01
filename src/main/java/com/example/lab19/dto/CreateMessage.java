package com.example.lab19.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.UUID;

@AllArgsConstructor
@Getter
public class CreateMessage {
    private String message;
    private UUID userID;
}
