package com.example.xsimulation.network;

public interface INetworkConnection {
    boolean connect();
    void sendPacket(NetworkPacket packet);
    NetworkPacket receivePacket();
    void disconnect();
}
