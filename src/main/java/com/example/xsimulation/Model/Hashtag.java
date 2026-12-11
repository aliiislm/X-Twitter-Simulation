package com.example.xsimulation.Model;

import java.util.ArrayList;

public class Hashtag {
    private int hashtagID;
    private String title;
    private int hashtagUsageCounter;


    public int getHashtagUsageCounter() {
        return hashtagUsageCounter;
    }

    public void setHashtagUsageCounter(int hashtagUsageCounter) {
        this.hashtagUsageCounter = hashtagUsageCounter;
    }

    public int getHashtagID() {
        return hashtagID;
    }

    public void setHashtagID(int hashtagID) {
        this.hashtagID = hashtagID;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
