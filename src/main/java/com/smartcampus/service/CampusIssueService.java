package com.smartcampus.service;

import com.smartcampus.model.CampusIssue;
import com.smartcampus.storage.FileStorage;

import java.util.List;
import java.util.UUID;

public class CampusIssueService {

    private static final String FILE_NAME = "campus-issues.dat";

    private List<CampusIssue> issues =
            FileStorage.loadList(FILE_NAME);

    public void reportIssue(String studentId,
                            String title,
                            String description,
                            String location) {

        CampusIssue issue = new CampusIssue(
                UUID.randomUUID().toString(),
                studentId,
                title,
                description,
                location
        );

        issues.add(issue);
        FileStorage.saveList(issues, FILE_NAME);
    }

    public List<CampusIssue> getAllIssues() {
        return issues;
    }

    public boolean updateIssueStatus(String issueId,
                                     String newStatus) {

        for (CampusIssue issue : issues) {
            if (issue.getIssueId().equals(issueId)) {
                issue.setStatus(newStatus);
                FileStorage.saveList(issues, FILE_NAME);
                return true;
            }
        }

        return false;
    }
}