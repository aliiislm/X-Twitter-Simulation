package com.example.xsimulation.Exception;

public class NotEnoughBalanceException extends AuthenticationException{
    public NotEnoughBalanceException() {
        super("You don't have enough balance!");
    }
}
