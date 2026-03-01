package com.example.lab19.respository;

import com.example.lab19.model.MessageModel;

import java.util.List;
import java.util.UUID;

public interface MessageRepository {
    List<MessageModel> getAllMessages();
    List<MessageModel> searchMessages(String keyword);
    boolean sendMessage(UUID userID,String message);
    boolean deleteMessage(UUID userID, UUID messageID);
    MessageModel getMessage(UUID messageID);
    boolean editMessage(UUID userID, UUID messageID, String newMessage);

}
