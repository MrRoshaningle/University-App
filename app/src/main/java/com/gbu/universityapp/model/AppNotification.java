package com.gbu.universityapp.model;

public class AppNotification {
    private String id;
    private String message;
    private String targetRole;
    private String senderId;
    private long createdAt;

    public AppNotification() {
    }

    public AppNotification(String id, String message, String targetRole, String senderId, long createdAt) {
        this.id = id;
        this.message = message;
        this.targetRole = targetRole;
        this.senderId = senderId;
        this.createdAt = createdAt;
    }

    public String getId() {
        return id;
    }

    public String getMessage() {
        return message;
    }

    public String getTargetRole() {
        return targetRole;
    }

    public String getSenderId() {
        return senderId;
    }

    public long getCreatedAt() {
        return createdAt;
    }
}
