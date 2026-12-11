package com.example.xsimulation.Exception;

public class WrongPasswordException extends AuthenticationException{

    public WrongPasswordException() {
        super("Wrong Password!");
    }
}
