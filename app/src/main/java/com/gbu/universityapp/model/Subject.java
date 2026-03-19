package com.gbu.universityapp.model;

public class Subject {
    private String id;
    private String code;
    private String title;
    private String facultyId;

    public Subject() {
    }

    public Subject(String id, String code, String title, String facultyId) {
        this.id = id;
        this.code = code;
        this.title = title;
        this.facultyId = facultyId;
    }

    public String getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getFacultyId() {
        return facultyId;
    }
}
