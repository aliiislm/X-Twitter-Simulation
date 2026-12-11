package com.example.xsimulation.network;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class ChatClient implements INetworkConnection {

    private Socket socket;
    private ObjectOutputStream output;
    private ObjectInputStream input;

    @Override
    public boolean connect() {
        try {
            socket = new Socket("localhost", 5000);
            output = new ObjectOutputStream(socket.getOutputStream());
            input = new ObjectInputStream(socket.getInputStream());
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    @Override
    public void sendPacket(NetworkPacket packet) {
        try {
            output.writeObject(packet);
            output.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public NetworkPacket receivePacket() {
        try {
            return (NetworkPacket) input.readObject();
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public void disconnect() {
        try {
            if (socket != null && !socket.isClosed()) {
                socket.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}