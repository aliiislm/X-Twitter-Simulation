package com.example.xsimulation.Exception;

public class DuplicateUsernameException extends AuthenticationException {
    public DuplicateUsernameException() {
        super("Username already exists!");
    }
}
