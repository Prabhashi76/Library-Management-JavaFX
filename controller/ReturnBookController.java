package org.example.librarymanagmentui.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import org.example.librarymanagmentui.model.IssueRecord;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class ReturnBookController {

    private static final double FINE_PER_OVERDUE_DAY = 20.0;

    @FXML private TextField txtIssueId;
    @FXML private DatePicker dpReturnDate;
    @FXML private ComboBox<String> cmbCondition;
    @FXML private TextField txtFine;
    @FXML private Label lblStatus;

    @FXML private TableView<IssueRecord> tblIssued;
    @FXML private TableColumn<IssueRecord, String> colIssueId;
    @FXML private TableColumn<IssueRecord, String> colMemberId;
    @FXML private TableColumn<IssueRecord, String> colIsbn;
    @FXML private TableColumn<IssueRecord, LocalDate> colIssueDate;
    @FXML private TableColumn<IssueRecord, LocalDate> colDueDate;
    @FXML private TableColumn<IssueRecord, String> colStatus;

    private final ObservableList<IssueRecord> issuedRecords = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        dpReturnDate.setValue(LocalDate.now());
        cmbCondition.getItems().addAll("Good", "Damaged", "Lost");
        cmbCondition.getSelectionModel().selectFirst();
        txtFine.setText("0.00");

        colIssueId.setCellValueFactory(new PropertyValueFactory<>("issueId"));
        colMemberId.setCellValueFactory(new PropertyValueFactory<>("memberId"));
        colIsbn.setCellValueFactory(new PropertyValueFactory<>("bookIsbn"));
        colIssueDate.setCellValueFactory(new PropertyValueFactory<>("issueDate"));
        colDueDate.setCellValueFactory(new PropertyValueFactory<>("dueDate"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        // Demo active issues (shared list / DB connect කරනකම් test කරන්න)
        LocalDate today = LocalDate.now();
        issuedRecords.addAll(
                new IssueRecord("ISS-001", "M001", "978-0132350884", today.minusDays(20), today.minusDays(6), "Issued"),
                new IssueRecord("ISS-002", "M002", "978-0073383095", today.minusDays(5), today.plusDays(9), "Issued")
        );

        tblIssued.setItems(issuedRecords);

        tblIssued.getSelectionModel().selectedItemProperty().addListener((obs, oldRec, selected) -> {
            if (selected != null) {
                txtIssueId.setText(selected.getIssueId());
                calculateAndSetFine(selected);
            }
        });

        dpReturnDate.valueProperty().addListener((obs, oldDate, newDate) -> {
            IssueRecord selected = findTargetRecord();
            if (selected != null) {
                calculateAndSetFine(selected);
            }
        });
    }

    private IssueRecord findTargetRecord() {
        IssueRecord selected = tblIssued.getSelectionModel().getSelectedItem();
        if (selected != null) {
            return selected;
        }
        String issueId = txtIssueId.getText() == null ? "" : txtIssueId.getText().trim();
        if (issueId.isEmpty()) {
            return null;
        }
        for (IssueRecord record : issuedRecords) {
            if (record.getIssueId().equalsIgnoreCase(issueId)) {
                return record;
            }
        }
        return null;
    }

    private void calculateAndSetFine(IssueRecord record) {
        LocalDate returnDate = dpReturnDate.getValue() == null ? LocalDate.now() : dpReturnDate.getValue();
        long overdueDays = ChronoUnit.DAYS.between(record.getDueDate(), returnDate);
        double fine = overdueDays > 0 ? overdueDays * FINE_PER_OVERDUE_DAY : 0.0;
        txtFine.setText(String.format("%.2f", fine));
    }

    @FXML
    private void handleReturnBook() {
        IssueRecord target = findTargetRecord();
        String issueId = txtIssueId.getText() == null ? "" : txtIssueId.getText().trim();
        LocalDate returnDate = dpReturnDate.getValue();
        String condition = cmbCondition.getValue();

        if (issueId.isEmpty() || returnDate == null || condition == null) {
            setError("Issue ID, Return Date සහ Condition පුරවන්න.");
            return;
        }

        if (target == null) {
            setError("Active issued list එකේ \"" + issueId + "\" හමු වුණේ නැහැ.");
            return;
        }

        double fine;
        try {
            fine = Double.parseDouble(txtFine.getText().trim());
            if (fine < 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            setError("Fine සඳහා valid amount එකක් දාන්න.");
            return;
        }

        issuedRecords.remove(target);
        lblStatus.setStyle("-fx-text-fill: #15803d;");
        lblStatus.setText(String.format(
                "Returned %s (%s) — Condition: %s, Fine: Rs. %.2f",
                target.getIssueId(), target.getBookIsbn(), condition, fine
        ));
        handleClear();
    }

    @FXML
    private void handleClear() {
        tblIssued.getSelectionModel().clearSelection();
        txtIssueId.clear();
        dpReturnDate.setValue(LocalDate.now());
        cmbCondition.getSelectionModel().selectFirst();
        txtFine.setText("0.00");
    }

    private void setError(String msg) {
        lblStatus.setStyle("-fx-text-fill: #dc2626;");
        lblStatus.setText(msg);
    }
}