package com.example.xsimulation.Exception;

public class AlreadyFollowingException extends Exception {
    public AlreadyFollowingException() {
        super("You are already following this user.");
    }
}