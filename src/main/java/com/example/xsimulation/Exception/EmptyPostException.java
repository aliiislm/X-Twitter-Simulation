package com.example.xsimulation.Exception;

public class EmptyPostException extends Exception{
    public EmptyPostException() {
        super("Post can not be empty");
    }
}
