package com.smartcampus.model;

import java.io.Serializable;

public class LostFoundItem implements Serializable {

    private static final long serialVersionUID = 1L;

    private String itemId;
    private String studentId;
    private String itemName;
    private String description;
    private String location;
    private String type;
    private String status;

    public LostFoundItem(String itemId, String studentId,
                         String itemName, String description,
                         String location, String type) {

        this.itemId = itemId;
        this.studentId = studentId;
        this.itemName = itemName;
        this.description = description;
        this.location = location;
        this.type = type;
        this.status = "Open";
    }

    public String getItemId() {
        return itemId;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getItemName() {
        return itemName;
    }

    public String getDescription() {
        return description;
    }

    public String getLocation() {
        return location;
    }

    public String getType() {
        return type;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}