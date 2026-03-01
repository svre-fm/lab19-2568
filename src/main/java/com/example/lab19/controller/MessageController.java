package com.example.lab19.controller;


import com.example.lab19.dto.CreateMessage;
import com.example.lab19.dto.EditMessage;
import com.example.lab19.model.MessageModel;
import com.example.lab19.respository.MessageRepository;
import lombok.RequiredArgsConstructor;
import org.apache.logging.log4j.message.Message;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/message")
@RequiredArgsConstructor
public class MessageController {
    private final MessageRepository messageRepository;

    @GetMapping
    public List<MessageModel> getMessages() {
        return messageRepository.getAllMessages();
    }

    @PostMapping("/send")
    public boolean sendMessage(@RequestBody CreateMessage message) {
        return messageRepository.sendMessage(message.getUserID(), message.getMessage());
    }

    @DeleteMapping("/{userID}/{messageID}")
    public boolean deleteMessage(@PathVariable("userID") UUID userID, @PathVariable("messageID") UUID messageID) {
        return messageRepository.deleteMessage(userID, messageID);
    }

    @GetMapping("/search")
    public List<MessageModel> searchMessages(@RequestParam("filter") String keyword) {
        return messageRepository.searchMessages(keyword);
    }

    @PutMapping("/edit")
    public boolean editMessage(@RequestBody EditMessage editMessage) {
        return messageRepository.editMessage(
                editMessage.getUserID(),
                editMessage.getMessageID(),
                editMessage.getNewMessage()
        );
    }
}
