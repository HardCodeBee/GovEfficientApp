package com.example.govefficientapp.View.AI;

/**
 * Model class representing a single chat message in the conversation.
 * Each message has a textual content and a flag indicating whether it
 * was sent by the user or received from the AI.
 * @author Howard Zhang
 */
public class Message {
    private String content;
    private boolean isFromUser;

    // Constructor to initialize a Message object with content and sender flag
    public Message(String content, boolean isFromUser) {
        this.content = content;
        this.isFromUser = isFromUser;
    }

    // Getter method for message content
    public String getContent() {
        return content;
    }

    // Getter method to check if the message is from the user
    public boolean isFromUser() {
        return isFromUser;
    }
}