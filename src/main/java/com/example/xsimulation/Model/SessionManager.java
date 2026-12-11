package com.example.xsimulation.Model;

import com.example.xsimulation.network.ChatClient;

public class SessionManager {
    private static SessionManager instance;
    private User currentUser;
    private ChatClient chatClient;

    private SessionManager() {}

    public static SessionManager getInstance() {
        if (instance == null) {
            instance = new SessionManager();
        }
        return instance;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public void setCurrentUser(User user) {
        this.currentUser = user;
    }

    public boolean isLoggedIn() {
        return currentUser != null;
    }

    public void logout() {
        currentUser = null;
        if(chatClient != null){
            chatClient.disconnect();
            chatClient = null;
        }
    }

    public ChatClient getChatClient() {
        return chatClient;
    }

    public void setChatClient(ChatClient chatClient) {
        this.chatClient = chatClient;
    }
}