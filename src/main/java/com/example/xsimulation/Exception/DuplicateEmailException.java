package com.example.xsimulation.Exception;

public class DuplicateEmailException extends AuthenticationException{
    public DuplicateEmailException() {
        super("Email Already Exists");
    }
}
