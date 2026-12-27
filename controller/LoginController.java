package org.example.librarymanagmentui.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {

    @FXML
    private TextField txtUsername;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private Label lblError;

    @FXML
    private void handleLogin() {
        String username = txtUsername.getText().trim();
        String password = txtPassword.getText();

        if (username.isEmpty() || password.isEmpty()) {
            lblError.setText("Please enter both username and password.");
            showAlert(Alert.AlertType.WARNING, "Validation Error", "Username and password are required.");
            return;
        }

        if (username.equals("admin") && password.equals("1234")) {
            lblError.setText("");
            showAlert(Alert.AlertType.INFORMATION, "Login Success", "Welcome, Librarian!");
            // Next step: load dashboard.fxml here
        } else {
            lblError.setText("Invalid username or password.");
            showAlert(Alert.AlertType.ERROR, "Login Failed", "Invalid credentials. Try admin / 1234.");
        }
    }

    @FXML
    private void handleClear() {
        txtUsername.clear();
        txtPassword.clear();
        lblError.setText("");
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}