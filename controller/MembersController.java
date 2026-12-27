package org.example.librarymanagmentui.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import org.example.librarymanagmentui.model.Member;

public class MembersController {

    @FXML private TextField txtMemberId;
    @FXML private TextField txtFullName;
    @FXML private TextField txtEmail;
    @FXML private TextField txtPhone;
    @FXML private ComboBox<String> cmbMembershipType;
    @FXML private Label lblStatus;

    @FXML private TableView<Member> tblMembers;
    @FXML private TableColumn<Member, String> colMemberId;
    @FXML private TableColumn<Member, String> colFullName;
    @FXML private TableColumn<Member, String> colEmail;
    @FXML private TableColumn<Member, String> colPhone;
    @FXML private TableColumn<Member, String> colMembershipType;

    private final ObservableList<Member> members = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        cmbMembershipType.getItems().addAll("Student", "Faculty", "Public");

        colMemberId.setCellValueFactory(new PropertyValueFactory<>("memberId"));
        colFullName.setCellValueFactory(new PropertyValueFactory<>("fullName"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colPhone.setCellValueFactory(new PropertyValueFactory<>("phone"));
        colMembershipType.setCellValueFactory(new PropertyValueFactory<>("membershipType"));

        tblMembers.setItems(members);
    }

    @FXML
    private void handleAddMember() {
        String memberId = txtMemberId.getText() == null ? "" : txtMemberId.getText().trim();
        String fullName = txtFullName.getText() == null ? "" : txtFullName.getText().trim();
        String email = txtEmail.getText() == null ? "" : txtEmail.getText().trim();
        String phone = txtPhone.getText() == null ? "" : txtPhone.getText().trim();
        String type = cmbMembershipType.getValue();

        if (memberId.isEmpty() || fullName.isEmpty() || email.isEmpty() || phone.isEmpty() || type == null) {
            lblStatus.setStyle("-fx-text-fill: #dc2626;");
            lblStatus.setText("සියලුම fields පුරවන්න.");
            return;
        }

        members.add(new Member(memberId, fullName, email, phone, type));
        lblStatus.setStyle("-fx-text-fill: #15803d;");
        lblStatus.setText("Member එක සාර්ථකව add වුණා.");
        handleClear();
    }

    @FXML
    private void handleClear() {
        txtMemberId.clear();
        txtFullName.clear();
        txtEmail.clear();
        txtPhone.clear();
        cmbMembershipType.getSelectionModel().clearSelection();
    }
}