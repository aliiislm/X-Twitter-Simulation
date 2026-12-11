package com.example.xsimulation.network;

import com.example.xsimulation.Controller.chatMessageController;
import com.example.xsimulation.Model.chatMessage;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;


public class ClientHandler implements Runnable {

    private Socket socket;
    private ObjectInputStream input;
    private ObjectOutputStream output;
    private chatMessageController controller;
    private int userId;

    public ClientHandler(Socket socket) throws Exception {
        this.socket = socket;
        controller = new chatMessageController();
        output = new ObjectOutputStream(socket.getOutputStream());
        input = new ObjectInputStream(socket.getInputStream());
        controller = new chatMessageController();
    }

    @Override
    public void run() {
        try {
            while (true) {
                NetworkPacket packet = (NetworkPacket) input.readObject();
                processPacket(packet);
            }
        } catch (Exception e) {
            disconnect();
        }
    }

    private void processPacket(NetworkPacket packet) {
        RequestType requestType = packet.getRequestType();

        if (requestType == RequestType.SEND) {
            chatMessage message = (chatMessage) packet.getData();
            controller.sendMessage(message);
            ClientHandler receiver = ChatServer.clients.get(message.getReceiverId());
            if (receiver != null) {
                receiver.sendPacket(new NetworkPacket(RequestType.SEND, message));
            }
            sendPacket(new NetworkPacket(RequestType.SEND, message));
        }
        else if (requestType == RequestType.SYNC_HISTORY) {
            int receiverId = (Integer) packet.getData();
            ArrayList<chatMessage> history = controller.getMessages(userId, receiverId);
            sendPacket(new NetworkPacket(RequestType.SYNC_HISTORY, history));
        }
        else if (requestType == RequestType.CONNECT) {
            userId = (Integer) packet.getData();
            ChatServer.clients.put(userId, this);
        }
        else if (requestType == RequestType.DISCONNECT) {
            disconnect();
        }
    }

    public void sendPacket(NetworkPacket packet) {
        try {
            output.writeObject(packet);
            output.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void disconnect() {
        try {
            if (socket != null) {
                socket.close();
                ChatServer.clients.remove(userId);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
