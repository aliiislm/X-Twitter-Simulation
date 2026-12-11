package com.example.xsimulation.Model;

import java.io.Serializable;
import java.sql.Time;

public class chatMessage implements Serializable {

    private int Messageid;
    private String content;
    private int senderId;
    private int receiverId;
    private MessageStatus status;
    private Time sendTime;

    public Time getSendTime() {
        return sendTime;
    }

    public void setSendTime(Time sendTime) {
        this.sendTime = sendTime;
    }

    public chatMessage(String content, int senderId, int receiverId) {
        this.content = content;
        this.senderId = senderId;
        this.receiverId = receiverId;
        sendTime = new Time(System.currentTimeMillis());
        this.status = MessageStatus.SENT;
    }

    public int getMessageid() {
        return Messageid;
    }

    public void setMessageid(int messageid) {
        this.Messageid = messageid;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public int getSenderId() {
        return senderId;
    }

    public void setSenderId(int senderId) {
        this.senderId = senderId;
    }

    public int getReceiverId() {
        return receiverId;
    }

    public void setReceiverId(int receiverId) {
        this.receiverId = receiverId;
    }

    public MessageStatus getStatus() {
        return status;
    }

    public void setStatus(MessageStatus status) {
        this.status = status;
    }

    @Override
    public String toString(){
        return content;
    }
}
