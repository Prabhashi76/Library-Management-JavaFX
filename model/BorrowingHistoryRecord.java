package org.example.librarymanagmentui.model;

import java.time.LocalDate;

public class BorrowingHistoryRecord {
    private final String memberId;
    private final String bookTitle;
    private final LocalDate issueDate;
    private final LocalDate dueDate;
    private final LocalDate returnDate;
    private final String status;

    public BorrowingHistoryRecord(String memberId, String bookTitle,
                                  LocalDate issueDate, LocalDate dueDate,
                                  LocalDate returnDate, String status) {
        this.memberId = memberId;
        this.bookTitle = bookTitle;
        this.issueDate = issueDate;
        this.dueDate = dueDate;
        this.returnDate = returnDate;
        this.status = status;
    }

    public String getMemberId() { return memberId; }
    public String getBookTitle() { return bookTitle; }
    public LocalDate getIssueDate() { return issueDate; }
    public LocalDate getDueDate() { return dueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public String getStatus() { return status; }
}