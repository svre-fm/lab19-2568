package com.example.lab19.controller;

import com.example.lab19.dto.CreateMessage;
import com.example.lab19.dto.DeleteMessage;
import com.example.lab19.dto.EditMessage;
import com.example.lab19.dto.TypingUser;
import com.example.lab19.respository.MessageRepository;
import com.example.lab19.respository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessageSendingOperations;
import org.springframework.stereotype.Controller;

import java.security.Principal;

@Controller
@RequiredArgsConstructor
public class WebsocketController {
    private final MessageRepository messageRepository;
    private final UserRepository userRepository;
    private final SimpMessageSendingOperations messagingTemplate;

    @MessageMapping("/chat/message")
    public void sendMessage(@Payload CreateMessage createMessage, Principal principal) {
        boolean isOperationSuccess = messageRepository.sendMessage(createMessage.getUserID(), createMessage.getMessage());
        if(isOperationSuccess) {
            messagingTemplate.convertAndSend("/topic/messages", messageRepository.getAllMessages());
        }else{
            messagingTemplate.convertAndSendToUser(principal.getName(), "/queue/errors", "Fail to send Message");
        }
    }

    @MessageMapping("/chat/edit-message")
    public void editMessage(@Payload EditMessage editMessage, Principal principal) {
        boolean isOperationSuccess = messageRepository.editMessage(editMessage.getUserID(),editMessage.getMessageID(),editMessage.getNewMessage());
        if(isOperationSuccess) {
            messagingTemplate.convertAndSend("/topic/messages", messageRepository.getAllMessages());
        }else{
            messagingTemplate.convertAndSendToUser(principal.getName(), "/queue/errors", "Fail to edit Message");
        }
    }

    @MessageMapping("/chat/delete-message")
    public void deleteMessage(@Payload DeleteMessage deleteMessage, Principal principal) {
        boolean isOperationSuccess = messageRepository.deleteMessage(deleteMessage.getUserID(),deleteMessage.getMessageID());
        if(isOperationSuccess) {
            messagingTemplate.convertAndSend("/topic/messages", messageRepository.getAllMessages());
        }else{
            messagingTemplate.convertAndSendToUser(principal.getName(), "/queue/errors", "Fail to delete Message");
        }
    }

    @MessageMapping("chat/typing")
    public void typing(@Payload TypingUser typingUser ) {
        userRepository.setTypingUser(typingUser.getUserID(), typingUser.isTyping());
        messagingTemplate.convertAndSend("/topic/typing", userRepository.getTypingUsers());
    }
}
