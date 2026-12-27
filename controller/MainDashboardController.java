package org.example.librarymanagmentui.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

public class MainDashboardController {

    @FXML
    private Label titleLabel;
    @FXML
    private Label userLabel;
    @FXML
    private Label totalBooksLabel;
    @FXML
    private Label totalMembersLabel;
    @FXML
    private Label issuedBooksLabel;
    @FXML
    private Label overdueLabel;
    @FXML
    private StackPane contentArea;
    @FXML
    private VBox overviewPane;

    @FXML
    public void initialize() {
        setStats(120, 45, 18, 3);
    }

    public void setCurrentUser(String username) {
        if (username != null && !username.isBlank()) {
            userLabel.setText("Welcome, " + username);
        }
    }

    public void setStats(int books, int members, int issued, int overdue) {
        totalBooksLabel.setText(String.valueOf(books));
        totalMembersLabel.setText(String.valueOf(members));
        issuedBooksLabel.setText(String.valueOf(issued));
        overdueLabel.setText(String.valueOf(overdue));
    }

    @FXML
    private void showOverview() {
        titleLabel.setText("Main Dashboard");
        contentArea.getChildren().setAll(overviewPane);
    }

    @FXML
    private void openBooks() {
        loadView("Books Management", "/org/example/librarymanagmentui/view/books-view.fxml");
    }

    @FXML
    private void openManageBooks() {
        loadView("Manage Books", "/org/example/librarymanagmentui/view/books-manage-view.fxml");
    }

    @FXML
    private void openMembers() {
        loadView("Members Management", "/org/example/librarymanagmentui/view/members-view.fxml");
    }

    @FXML
    private void openManageMembers() {
        loadView("Manage Members", "/org/example/librarymanagmentui/view/members-manage-view.fxml");
    }

    @FXML
    private void openIssueBook() {
        loadView("Issue Book", "/org/example/librarymanagmentui/view/issue-book-view.fxml");
    }
    @FXML
    private void openReturnBook() {
        loadView("Return Book", "/org/example/librarymanagmentui/view/return-book-view.fxml");
    }


    @FXML
    private void openTransactions() {
        loadView("Issue / Return", "/org/example/librarymanagmentui/view/transactions-view.fxml");
    }

    private void loadView(String title, String fxmlPath) {
        titleLabel.setText(title);
        try {
            var resource = getClass().getResource(fxmlPath);
            if (resource == null) {
                Label placeholder = new Label(title + " No screen (" + fxmlPath + ")");
                contentArea.getChildren().setAll(placeholder);
                return;
            }
            Node view = FXMLLoader.load(resource);
            contentArea.getChildren().setAll(view);
        } catch (IOException e) {
            e.printStackTrace();
            contentArea.getChildren().setAll(new Label("View load can't. " + e.getMessage()));
        }
    }
    @FXML
    private void openBorrowingHistory() {
        loadView("Borrowing History", "/org/example/librarymanagmentui/view/borrowing-history-view.fxml");
    }



    @FXML
    private void handleLogout() {
        try {
            var loginUrl = getClass().getResource("/org/example/librarymanagmentui/view/login.fxml");
            if (loginUrl == null) {
                System.err.println("login.fxml Not find .");
                return;
            }
            FXMLLoader loader = new FXMLLoader(loginUrl);
            Parent root = loader.load();
            Stage stage = (Stage) titleLabel.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Library Management - Login");
            stage.centerOnScreen();
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}