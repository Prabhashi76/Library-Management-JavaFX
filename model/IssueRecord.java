package org.example.librarymanagmentui.model;

import java.time.LocalDate;

public class IssueRecord {
    private final String issueId;
    private final String memberId;
    private final String bookIsbn;
    private final LocalDate issueDate;
    private final LocalDate dueDate;
    private final String status;

    public IssueRecord(String issueId, String memberId, String bookIsbn,
                       LocalDate issueDate, LocalDate dueDate, String status) {
        this.issueId = issueId;
        this.memberId = memberId;
        this.bookIsbn = bookIsbn;
        this.issueDate = issueDate;
        this.dueDate = dueDate;
        this.status = status;
    }

    public String getIssueId() { return issueId; }
    public String getMemberId() { return memberId; }
    public String getBookIsbn() { return bookIsbn; }
    public LocalDate getIssueDate() { return issueDate; }
    public LocalDate getDueDate() { return dueDate; }
    public String getStatus() { return status; }
}