package com.alibou.websocket.chat;

public class ChatMessage {

    private MessageType type;
    private String content;
    private String sender;

    // Getters
    public MessageType getType() { return type; }
    public String getContent() { return content; }
    public String getSender() { return sender; }

    // Setters
    public void setType(MessageType type) { this.type = type; }
    public void setContent(String content) { this.content = content; }
    public void setSender(String sender) { this.sender = sender; }

    // Builder
    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final ChatMessage msg = new ChatMessage();
        public Builder type(MessageType type) { msg.type = type; return this; }
        public Builder content(String content) { msg.content = content; return this; }
        public Builder sender(String sender) { msg.sender = sender; return this; }
        public ChatMessage build() { return msg; }
    }
}