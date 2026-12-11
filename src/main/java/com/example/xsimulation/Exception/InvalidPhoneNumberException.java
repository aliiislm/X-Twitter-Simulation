package com.example.xsimulation.Exception;

public class InvalidPhoneNumberException extends AuthenticationException{
    public InvalidPhoneNumberException() {
        super("Invalid Phone Number");
    }
}
