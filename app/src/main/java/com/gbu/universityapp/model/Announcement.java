package com.gbu.universityapp.model;

public class Announcement {
    private String id;
    private String title;
    private String message;
    private String createdBy;
    private long createdAt;

    public Announcement() {
    }

    public Announcement(String id, String title, String message, String createdBy, long createdAt) {
        this.id = id;
        this.title = title;
        this.message = message;
        this.createdBy = createdBy;
        this.createdAt = createdAt;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getMessage() {
        return message;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public long getCreatedAt() {
        return createdAt;
    }
}
