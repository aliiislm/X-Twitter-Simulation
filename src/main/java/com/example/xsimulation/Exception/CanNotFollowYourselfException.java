package com.example.xsimulation.Exception;

public class CanNotFollowYourselfException extends AuthenticationException{
    public CanNotFollowYourselfException() {
        super("You can not follow yourself!");
    }
}
