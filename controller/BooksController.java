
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
import org.example.librarymanagmentui.model.Book;

public class BooksController {

    @FXML private TextField txtTitle;
    @FXML private TextField txtAuthor;
    @FXML private TextField txtIsbn;
    @FXML private ComboBox<String> cmbCategory;
    @FXML private TextField txtCopies;
    @FXML private Label lblStatus;

    @FXML private TableView<Book> tblBooks;
    @FXML private TableColumn<Book, String> colTitle;
    @FXML private TableColumn<Book, String> colAuthor;
    @FXML private TableColumn<Book, String> colIsbn;
    @FXML private TableColumn<Book, String> colCategory;
    @FXML private TableColumn<Book, Integer> colCopies;

    private final ObservableList<Book> books = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        cmbCategory.getItems().addAll("Programming", "Mathematics", "Science", "Fiction", "History");

        colTitle.setCellValueFactory(new PropertyValueFactory<>("title"));
        colAuthor.setCellValueFactory(new PropertyValueFactory<>("author"));
        colIsbn.setCellValueFactory(new PropertyValueFactory<>("isbn"));
        colCategory.setCellValueFactory(new PropertyValueFactory<>("category"));
        colCopies.setCellValueFactory(new PropertyValueFactory<>("copies"));

        tblBooks.setItems(books);
    }

    @FXML
    private void handleAddBook() {
        String title = txtTitle.getText() == null ? "" : txtTitle.getText().trim();
        String author = txtAuthor.getText() == null ? "" : txtAuthor.getText().trim();
        String isbn = txtIsbn.getText() == null ? "" : txtIsbn.getText().trim();
        String category = cmbCategory.getValue();
        String copiesText = txtCopies.getText() == null ? "" : txtCopies.getText().trim();

        if (title.isEmpty() || author.isEmpty() || isbn.isEmpty() || category == null || copiesText.isEmpty()) {
            lblStatus.setStyle("-fx-text-fill: #dc2626;");
            lblStatus.setText("Fill all fields");
            return;
        }

        int copies;
        try {
            copies = Integer.parseInt(copiesText);
            if (copies <= 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            lblStatus.setStyle("-fx-text-fill: #dc2626;");
            lblStatus.setText("Add copies");
            return;
        }

        books.add(new Book(title, author, isbn, category, copies));
        lblStatus.setStyle("-fx-text-fill: #15803d;");
        lblStatus.setText("Succefully add Books");
        handleClear();
    }

    @FXML
    private void handleClear() {
        txtTitle.clear();
        txtAuthor.clear();
        txtIsbn.clear();
        cmbCategory.getSelectionModel().clearSelection();
        txtCopies.clear();
    }
}