package com.example.lab19.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.UUID;

@AllArgsConstructor
@Getter
public class TypingUser {
    private UUID userID;
    private boolean typing;
}
