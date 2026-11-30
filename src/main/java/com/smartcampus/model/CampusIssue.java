
package com.smartcampus.model;

import java.io.Serializable;

public class CampusIssue implements Serializable {

    private static final long serialVersionUID = 1L;

    private String issueId;
    private String studentId;
    private String title;
    private String description;
    private String location;
    private String status;

    public CampusIssue(String issueId, String studentId,
                       String title, String description,
                       String location) {

        this.issueId = issueId;
        this.studentId = studentId;
        this.title = title;
        this.description = description;
        this.location = location;
        this.status = "Pending";
    }

    public String getIssueId() {
        return issueId;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getLocation() {
        return location;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
