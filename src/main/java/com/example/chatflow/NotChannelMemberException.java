package com.example.chatflow;

public class NotChannelMemberException extends RuntimeException {
    public NotChannelMemberException(String message) {

        super(message);
    }
}
