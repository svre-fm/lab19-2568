package com.example.lab19.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.UUID;

@AllArgsConstructor
@Getter
public class DeleteMessage {
    private UUID userID;
    private UUID messageID;
}
