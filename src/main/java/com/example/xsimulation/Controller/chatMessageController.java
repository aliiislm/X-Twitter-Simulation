package com.example.xsimulation.Controller;

import com.example.xsimulation.Model.MessageStatus;
import com.example.xsimulation.Model.chatMessage;
import com.example.xsimulation.server.repository.IRepository;
import com.example.xsimulation.server.repository.MessageRepository;

import java.sql.SQLException;
import java.util.ArrayList;

public class chatMessageController {
    private IRepository<chatMessage> repository;

    public chatMessageController() throws SQLException {
        this.repository = MessageRepository.getInstance();
    }

    public boolean sendMessage(chatMessage message) {
        message.setStatus(MessageStatus.SENT);
        return repository.add(message);
    }

    public ArrayList<chatMessage> getMessages(int firstUserId, int secondUserId) {

        ArrayList<chatMessage> messages = new ArrayList<chatMessage>();
        for (chatMessage message : repository.findAll()) {
            boolean direction1 = message.getSenderId() == firstUserId && message.getReceiverId() == secondUserId;
            boolean direction2 = message.getSenderId() == secondUserId && message.getReceiverId() == firstUserId;
            if (direction1 || direction2) {
                messages.add(message);
            }
        }
        return messages;
    }

    public boolean changeStatus(int messageId, MessageStatus status) {

        chatMessage message = repository.findById(messageId);
        message.setStatus(status);
        return repository.update(messageId, message);
    }

}
