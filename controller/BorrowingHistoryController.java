package org.example.librarymanagmentui.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import org.example.librarymanagmentui.model.BorrowingHistoryRecord;

import java.time.LocalDate;

public class BorrowingHistoryController {

    @FXML private TextField txtSearch;
    @FXML private ComboBox<String> cmbStatusFilter;

    @FXML private TableView<BorrowingHistoryRecord> tblHistory;
    @FXML private TableColumn<BorrowingHistoryRecord, String> colMemberId;
    @FXML private TableColumn<BorrowingHistoryRecord, String> colBookTitle;
    @FXML private TableColumn<BorrowingHistoryRecord, LocalDate> colIssueDate;
    @FXML private TableColumn<BorrowingHistoryRecord, LocalDate> colDueDate;
    @FXML private TableColumn<BorrowingHistoryRecord, LocalDate> colReturnDate;
    @FXML private TableColumn<BorrowingHistoryRecord, String> colStatus;
    @FXML private Label lblCount;

    private final ObservableList<BorrowingHistoryRecord> masterList = FXCollections.observableArrayList();
    private FilteredList<BorrowingHistoryRecord> filteredList;

    @FXML
    public void initialize() {
        cmbStatusFilter.setItems(FXCollections.observableArrayList(
                "All", "Borrowed", "Returned", "Overdue"
        ));
        cmbStatusFilter.getSelectionModel().selectFirst();

        colMemberId.setCellValueFactory(new PropertyValueFactory<>("memberId"));
        colBookTitle.setCellValueFactory(new PropertyValueFactory<>("bookTitle"));
        colIssueDate.setCellValueFactory(new PropertyValueFactory<>("issueDate"));
        colDueDate.setCellValueFactory(new PropertyValueFactory<>("dueDate"));
        colReturnDate.setCellValueFactory(new PropertyValueFactory<>("returnDate"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        colReturnDate.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(LocalDate item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? null : (item == null ? "-" : item.toString()));
            }
        });

        colStatus.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(String status, boolean empty) {
                super.updateItem(status, empty);
                if (empty || status == null) {
                    setText(null);
                    setStyle("");
                    return;
                }
                setText(status);
                switch (status) {
                    case "Returned" -> setStyle("-fx-text-fill: #15803d; -fx-font-weight: bold;");
                    case "Overdue" -> setStyle("-fx-text-fill: #dc2626; -fx-font-weight: bold;");
                    default -> setStyle("-fx-text-fill: #2563eb; -fx-font-weight: bold;");
                }
            }
        });

        // Demo history records (DB/shared service connect කරනකම් test කරන්න)
        LocalDate today = LocalDate.now();
        masterList.addAll(
                new BorrowingHistoryRecord("M001", "Clean Code", today.minusDays(20), today.minusDays(6), null, "Overdue"),
                new BorrowingHistoryRecord("M002", "Discrete Mathematics", today.minusDays(14), today.minusDays(2), today.minusDays(3), "Returned"),
                new BorrowingHistoryRecord("M003", "A Brief History of Time", today.minusDays(4), today.plusDays(10), null, "Borrowed")
        );

        filteredList = new FilteredList<>(masterList, p -> true);
        tblHistory.setItems(filteredList);
        updateCount();

        txtSearch.textProperty().addListener((obs, oldVal, newVal) -> applyFilters());
        cmbStatusFilter.valueProperty().addListener((obs, oldVal, newVal) -> applyFilters());
    }

    private void applyFilters() {
        String query = txtSearch.getText() == null ? "" : txtSearch.getText().trim().toLowerCase();
        String status = cmbStatusFilter.getValue();

        filteredList.setPredicate(record -> {
            boolean matchesStatus = status == null || "All".equals(status)
                    || status.equalsIgnoreCase(record.getStatus());
            if (!matchesStatus) {
                return false;
            }
            if (query.isEmpty()) {
                return true;
            }
            return record.getMemberId().toLowerCase().contains(query)
                    || record.getBookTitle().toLowerCase().contains(query);
        });
        updateCount();
    }

    @FXML
    private void handleReset() {
        txtSearch.clear();
        cmbStatusFilter.getSelectionModel().selectFirst();
    }

    private void updateCount() {
        lblCount.setText("Total records: " + filteredList.size());
    }
}