package com.example.xsimulation.Exception;

public class UserNotFoundException extends AuthenticationException{
    public UserNotFoundException() {
        super("User Not Found!");
    }
}
