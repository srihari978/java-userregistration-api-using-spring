package com.codingshuttle.youtube.hospitalManegment.Execption;

public class UserAlreadyExistsException extends RuntimeException {
    public UserAlreadyExistsException(String message){
        super(message);
    }
}
