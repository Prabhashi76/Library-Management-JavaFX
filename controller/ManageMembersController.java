package org.example.librarymanagmentui.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import org.example.librarymanagmentui.model.Member;

import java.util.Optional;

public class ManageMembersController {

    @FXML private TextField txtSearch;
    @FXML private ComboBox<String> cmbFilterType;

    @FXML private TableView<Member> tblMembers;
    @FXML private TableColumn<Member, String> colMemberId;
    @FXML private TableColumn<Member, String> colFullName;
    @FXML private TableColumn<Member, String> colEmail;
    @FXML private TableColumn<Member, String> colPhone;
    @FXML private TableColumn<Member, String> colMembershipType;
    @FXML private Label lblStatus;

    @FXML private TextField txtEditMemberId;
    @FXML private TextField txtEditFullName;
    @FXML private TextField txtEditEmail;
    @FXML private TextField txtEditPhone;
    @FXML private ComboBox<String> cmbEditType;

    private final ObservableList<Member> masterMembers = FXCollections.observableArrayList();
    private FilteredList<Member> filteredMembers;

    @FXML
    public void initialize() {
        ObservableList<String> types = FXCollections.observableArrayList("Student", "Faculty", "Public");
        cmbEditType.setItems(types);

        ObservableList<String> filterOptions = FXCollections.observableArrayList("All");
        filterOptions.addAll(types);
        cmbFilterType.setItems(filterOptions);
        cmbFilterType.getSelectionModel().selectFirst();

        colMemberId.setCellValueFactory(new PropertyValueFactory<>("memberId"));
        colFullName.setCellValueFactory(new PropertyValueFactory<>("fullName"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colPhone.setCellValueFactory(new PropertyValueFactory<>("phone"));
        colMembershipType.setCellValueFactory(new PropertyValueFactory<>("membershipType"));

        // Demo data (DB/shared list connect කරනකම් test කරන්න)
        masterMembers.addAll(
                new Member("M001", "Kasun Perera", "kasun@example.com", "0771234567", "Student"),
                new Member("M002", "Nimali Silva", "nimali@example.com", "0712345678", "Faculty"),
                new Member("M003", "Tharindu Jayawardena", "tharindu@example.com", "0763456789", "Public")
        );

        filteredMembers = new FilteredList<>(masterMembers, p -> true);
        tblMembers.setItems(filteredMembers);

        txtSearch.textProperty().addListener((obs, oldVal, newVal) -> applyFilters());
        cmbFilterType.valueProperty().addListener((obs, oldVal, newVal) -> applyFilters());

        tblMembers.getSelectionModel().selectedItemProperty().addListener((obs, oldMember, selected) -> {
            if (selected != null) {
                populateForm(selected);
            }
        });
    }

    private void applyFilters() {
        String query = txtSearch.getText() == null ? "" : txtSearch.getText().trim().toLowerCase();
        String type = cmbFilterType.getValue();

        filteredMembers.setPredicate(member -> {
            boolean matchesType = type == null || "All".equals(type)
                    || type.equalsIgnoreCase(member.getMembershipType());
            if (!matchesType) {
                return false;
            }
            if (query.isEmpty()) {
                return true;
            }
            return member.getMemberId().toLowerCase().contains(query)
                    || member.getFullName().toLowerCase().contains(query)
                    || member.getEmail().toLowerCase().contains(query)
                    || member.getPhone().toLowerCase().contains(query);
        });
    }

    private void populateForm(Member member) {
        txtEditMemberId.setText(member.getMemberId());
        txtEditFullName.setText(member.getFullName());
        txtEditEmail.setText(member.getEmail());
        txtEditPhone.setText(member.getPhone());
        cmbEditType.setValue(member.getMembershipType());
        lblStatus.setText("Editing: " + member.getFullName());
    }

    @FXML
    private void handleUpdateMember() {
        Member selected = tblMembers.getSelectionModel().getSelectedItem();
        if (selected == null) {
            setError("Update කරන්න member කෙනෙක් select කරන්න.");
            return;
        }

        String memberId = txtEditMemberId.getText() == null ? "" : txtEditMemberId.getText().trim();
        String fullName = txtEditFullName.getText() == null ? "" : txtEditFullName.getText().trim();
        String email = txtEditEmail.getText() == null ? "" : txtEditEmail.getText().trim();
        String phone = txtEditPhone.getText() == null ? "" : txtEditPhone.getText().trim();
        String type = cmbEditType.getValue();

        if (memberId.isEmpty() || fullName.isEmpty() || email.isEmpty() || phone.isEmpty() || type == null) {
            setError("සියලුම fields පුරවන්න.");
            return;
        }

        int masterIndex = masterMembers.indexOf(selected);
        if (masterIndex >= 0) {
            masterMembers.set(masterIndex, new Member(memberId, fullName, email, phone, type));
            tblMembers.getSelectionModel().select(masterIndex);
            lblStatus.setStyle("-fx-text-fill: #15803d;");
            lblStatus.setText("Member update වුණා.");
        }
    }

    @FXML
    private void handleDeleteMember() {
        Member selected = tblMembers.getSelectionModel().getSelectedItem();
        if (selected == null) {
            setError("Delete කරන්න member කෙනෙක් select කරන්න.");
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirm Delete");
        confirm.setHeaderText(null);
        confirm.setContentText("\"" + selected.getFullName() + "\" (" + selected.getMemberId() + ") delete කරන්නද?");
        Optional<ButtonType> result = confirm.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.OK) {
            masterMembers.remove(selected);
            handleClearSelection();
            lblStatus.setStyle("-fx-text-fill: #15803d;");
            lblStatus.setText("Member delete වුණා.");
        }
    }

    @FXML
    private void handleResetFilter() {
        txtSearch.clear();
        cmbFilterType.getSelectionModel().selectFirst();
    }

    @FXML
    private void handleClearSelection() {
        tblMembers.getSelectionModel().clearSelection();
        txtEditMemberId.clear();
        txtEditFullName.clear();
        txtEditEmail.clear();
        txtEditPhone.clear();
        cmbEditType.getSelectionModel().clearSelection();
        lblStatus.setStyle("-fx-text-fill: #475569;");
        lblStatus.setText("Select a row to edit or delete.");
    }

    private void setError(String msg) {
        lblStatus.setStyle("-fx-text-fill: #dc2626;");
        lblStatus.setText(msg);
    }
}