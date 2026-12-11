package com.example.xsimulation.server.repository;

import com.example.xsimulation.Model.chatMessage;
import com.example.xsimulation.Model.MessageStatus;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MessageRepository implements IRepository<chatMessage> {

    private String username;
    private String password;
    private String URL;
    private Connection connection;

    private static MessageRepository messageRepository;

    private MessageRepository() throws SQLException {
        this.URL = "jdbc:mysql://localhost/x_simulation";
        this.username = "root";
        this.password = "aliii86slm";
        this.connection = DriverManager.getConnection(URL, username, password);
    }

    public static MessageRepository getInstance() throws SQLException {
        if (messageRepository == null) {
            messageRepository = new MessageRepository();
        }
        return messageRepository;
    }

    @Override
    public boolean add(chatMessage entity) {
        try {
            String cmd = "INSERT INTO messages (senderId, receiverId, content, sendTime, status) VALUES(?, ?, ?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(cmd);
            statement.setInt(1, entity.getSenderId());
            statement.setInt(2, entity.getReceiverId());
            statement.setString(3, entity.getContent());
            statement.setTime(4, entity.getSendTime());
            statement.setString(5, entity.getStatus().toString());
            statement.execute();
        } catch (SQLException e) {
            return false;
        }
        return true;
    }

    @Override
    public boolean delete(int id) {
        try {
            String cmd = "DELETE FROM messages WHERE id = ?";
            PreparedStatement statement = connection.prepareStatement(cmd);
            statement.setInt(1, id);
            statement.execute();
        } catch (SQLException e) {
            return false;
        }
        return true;
    }

    @Override
    public boolean update(int id, chatMessage entity) {
        try {
            String cmd = "UPDATE messages SET content = ?, status = ? WHERE id = ?";
            PreparedStatement statement = connection.prepareStatement(cmd);
            statement.setString(1, entity.getContent());
            statement.setString(2, entity.getStatus().toString());
            statement.setInt(3, id);
            statement.execute();
        } catch (SQLException e) {
            return false;
        }
        return true;
    }

    @Override
    public List<chatMessage> findAll() {
        List<chatMessage> chatMessages = new ArrayList<chatMessage>();
        try {
            String cmd = "SELECT * FROM messages";
            PreparedStatement statement = connection.prepareStatement(cmd);
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                int senderId = resultSet.getInt("senderId");
                int receiverId = resultSet.getInt("receiverId");
                String content = resultSet.getString("content");
                Time sendTime = resultSet.getTime("sendTime");
                MessageStatus status = MessageStatus.valueOf(resultSet.getString("status"));

                chatMessage chatMessage = new chatMessage(content, senderId, receiverId);
                chatMessage.setSendTime(sendTime);
                chatMessage.setMessageid(id);
                chatMessage.setStatus(status);

                chatMessages.add(chatMessage);
            }
        } catch (SQLException e) {
            return null;
        }
        return chatMessages;
    }

    @Override
    public chatMessage findById(int id) {
        chatMessage chatMessage;
        try {
            String cmd = "SELECT * FROM messages WHERE id = ?";
            PreparedStatement statement = connection.prepareStatement(cmd);
            statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();
            int senderId = resultSet.getInt("senderId");
            int receiverId = resultSet.getInt("receiverId");
            String content = resultSet.getString("content");
            Time sendTime = resultSet.getTime("sendTime");
            MessageStatus status = MessageStatus.valueOf(resultSet.getString("status"));

            chatMessage = new chatMessage(content, senderId, receiverId);
            chatMessage.setSendTime(sendTime);
            chatMessage.setMessageid(id);
            chatMessage.setStatus(status);
        }
        catch (SQLException e){
            return  null;
        }
        return chatMessage;
    }
}
