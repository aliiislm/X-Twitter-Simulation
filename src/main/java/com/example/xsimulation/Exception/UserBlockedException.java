package com.example.xsimulation.Exception;

public class UserBlockedException extends Exception {
    public UserBlockedException() {
        super("You cannot perform this action because the user is blocked.");
    }
}