package org.example.librarymanagmentui.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import org.example.librarymanagmentui.model.IssueRecord;

import java.time.LocalDate;

public class IssueBookController {

    @FXML private TextField txtMemberId;
    @FXML private TextField txtIsbn;
    @FXML private DatePicker dpIssueDate;
    @FXML private DatePicker dpDueDate;
    @FXML private Label lblStatus;

    @FXML private TableView<IssueRecord> tblIssued;
    @FXML private TableColumn<IssueRecord, String> colIssueId;
    @FXML private TableColumn<IssueRecord, String> colMemberId;
    @FXML private TableColumn<IssueRecord, String> colIsbn;
    @FXML private TableColumn<IssueRecord, LocalDate> colIssueDate;
    @FXML private TableColumn<IssueRecord, LocalDate> colDueDate;
    @FXML private TableColumn<IssueRecord, String> colStatus;

    private final ObservableList<IssueRecord> records = FXCollections.observableArrayList();
    private int counter = 1;

    @FXML
    public void initialize() {
        LocalDate today = LocalDate.now();
        dpIssueDate.setValue(today);
        dpDueDate.setValue(today.plusDays(14));

        colIssueId.setCellValueFactory(new PropertyValueFactory<>("issueId"));
        colMemberId.setCellValueFactory(new PropertyValueFactory<>("memberId"));
        colIsbn.setCellValueFactory(new PropertyValueFactory<>("bookIsbn"));
        colIssueDate.setCellValueFactory(new PropertyValueFactory<>("issueDate"));
        colDueDate.setCellValueFactory(new PropertyValueFactory<>("dueDate"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        tblIssued.setItems(records);
    }

    @FXML
    private void handleIssueBook() {
        String memberId = txtMemberId.getText() == null ? "" : txtMemberId.getText().trim();
        String isbn = txtIsbn.getText() == null ? "" : txtIsbn.getText().trim();
        LocalDate issueDate = dpIssueDate.getValue();
        LocalDate dueDate = dpDueDate.getValue();

        if (memberId.isEmpty() || isbn.isEmpty() || issueDate == null || dueDate == null) {
            setError("සියලුම fields පුරවන්න.");
            return;
        }

        if (dueDate.isBefore(issueDate)) {
            setError("Due Date එක Issue Date එකට කලින් වෙන්න බැහැ.");
            return;
        }

        String issueId = String.format("ISS-%03d", counter++);
        records.add(new IssueRecord(issueId, memberId, isbn, issueDate, dueDate, "Issued"));

        lblStatus.setStyle("-fx-text-fill: #15803d;");
        lblStatus.setText("Book එක issue වුණා (" + issueId + ").");
        handleClear();
    }

    @FXML
    private void handleClear() {
        txtMemberId.clear();
        txtIsbn.clear();
        LocalDate today = LocalDate.now();
        dpIssueDate.setValue(today);
        dpDueDate.setValue(today.plusDays(14));
    }

    private void setError(String msg) {
        lblStatus.setStyle("-fx-text-fill: #dc2626;");
        lblStatus.setText(msg);
    }
}