package com.example.lab19.Configuration;

import com.example.lab19.respository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.context.event.EventListener;
import org.springframework.messaging.simp.SimpMessageSendingOperations;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionConnectedEvent;
import org.springframework.web.socket.messaging.SessionDisconnectEvent;

import java.util.UUID;

@Component
@AllArgsConstructor
public class WebsocketEventListener {
    private final UserRepository userRepository;
    private final SimpMessageSendingOperations messagingTemplate;
    private final MessageSource messageSource;

    @EventListener
    public void onConnect(SessionConnectedEvent event) {
        userRepository.increaseUserCount();
        messagingTemplate.convertAndSend("/topic/user-number", userRepository.getUserCount());
        messagingTemplate.convertAndSend("/topic/user-list", userRepository.getAllUsers());
    }

    @EventListener
    public void onDisconnect(SessionDisconnectEvent event) {
        userRepository.decreaseUserCount();
        assert event.getUser() != null;
        UUID userID = UUID.fromString(event.getUser().getName());
        userRepository.removeUser(userID);
        userRepository.setTypingUser(userID,false);
        messagingTemplate.convertAndSend("/topic/user-number", userRepository.getUserCount());
        messagingTemplate.convertAndSend("/topic/user-list", userRepository.getAllUsers());
        messagingTemplate.convertAndSend("/topic/typing", userRepository.getTypingUsers());

    }
}
