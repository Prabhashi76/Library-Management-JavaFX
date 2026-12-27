package org.example.librarymanagmentui.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Optional;

public class LoginController {

    @FXML private TextField txtUsername;
    @FXML private PasswordField txtPassword;
    @FXML private Label lblError;
    @FXML private Button btnLogin;
    @FXML private Button btnClear;

    @FXML
    private void handleLogin() {
        String username = txtUsername.getText() == null ? "" : txtUsername.getText().trim();
        String password = txtPassword.getText() == null ? "" : txtPassword.getText();

        if (username.isEmpty() || password.isEmpty()) {
            lblError.setText("Username සහ Password දෙකම ඇතුළත් කරන්න.");
            return;
        }

        // Demo credentials check (අවශ්‍ය නම් DB/auth logic එක මෙතනට දාන්න)
        if ("admin".equals(username) && "1234".equals(password)) {
            lblError.setText("");

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Login Success");
            alert.setHeaderText(null);
            alert.setContentText("Welcome, Librarian!");
            Optional<ButtonType> result = alert.showAndWait();

            if (result.isPresent() && result.get() == ButtonType.OK) {
                openMainDashboard(username);
            }
        } else {
            lblError.setText("Username හෝ Password වැරදියි.");
        }
    }

    @FXML
    private void handleClear() {
        txtUsername.clear();
        txtPassword.clear();
        lblError.setText("");
    }

    private void openMainDashboard(String username) {
        try {
            var fxmlUrl = getClass().getResource("/org/example/librarymanagmentui/view/MainDashboard.fxml");
            if (fxmlUrl == null) {
                showAlert(Alert.AlertType.ERROR, "File Not Found", "MainDashboard.fxml හමු වුණේ නැහැ.");
                return;
            }

            FXMLLoader loader = new FXMLLoader(fxmlUrl);
            Parent root = loader.load();

            MainDashboardController controller = loader.getController();
            if (controller != null) {
                controller.setCurrentUser(username);
            }

            Stage stage = (Stage) txtUsername.getScene().getWindow();
            stage.setScene(new Scene(root, 1000, 620));
            stage.setTitle("Library Management System - Dashboard");
            stage.centerOnScreen();
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Navigation Error", "MainDashboard.fxml load කරන්න බැරි වුණා.");
        }
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}