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
import org.example.librarymanagmentui.model.Book;

import java.util.Optional;

public class ManageBooksController {

    @FXML private TextField txtSearch;
    @FXML private ComboBox<String> cmbFilterCategory;

    @FXML private TableView<Book> tblBooks;
    @FXML private TableColumn<Book, String> colTitle;
    @FXML private TableColumn<Book, String> colAuthor;
    @FXML private TableColumn<Book, String> colIsbn;
    @FXML private TableColumn<Book, String> colCategory;
    @FXML private TableColumn<Book, Integer> colCopies;
    @FXML private Label lblStatus;

    @FXML private TextField txtEditTitle;
    @FXML private TextField txtEditAuthor;
    @FXML private TextField txtEditIsbn;
    @FXML private ComboBox<String> cmbEditCategory;
    @FXML private TextField txtEditCopies;

    private final ObservableList<Book> masterBooks = FXCollections.observableArrayList();
    private FilteredList<Book> filteredBooks;

    @FXML
    public void initialize() {
        ObservableList<String> categories = FXCollections.observableArrayList(
                "Programming", "Mathematics", "Science", "Fiction", "History"
        );
        cmbEditCategory.setItems(categories);

        ObservableList<String> filterOptions = FXCollections.observableArrayList("All");
        filterOptions.addAll(categories);
        cmbFilterCategory.setItems(filterOptions);
        cmbFilterCategory.getSelectionModel().selectFirst();

        colTitle.setCellValueFactory(new PropertyValueFactory<>("title"));
        colAuthor.setCellValueFactory(new PropertyValueFactory<>("author"));
        colIsbn.setCellValueFactory(new PropertyValueFactory<>("isbn"));
        colCategory.setCellValueFactory(new PropertyValueFactory<>("category"));
        colCopies.setCellValueFactory(new PropertyValueFactory<>("copies"));

        // Demo data (DB/shared list connect කරනකම් test කරන්න)
        masterBooks.addAll(
                new Book("Clean Code", "Robert C. Martin", "978-0132350884", "Programming", 5),
                new Book("Discrete Mathematics", "Kenneth Rosen", "978-0073383095", "Mathematics", 3),
                new Book("A Brief History of Time", "Stephen Hawking", "978-0553380163", "Science", 4)
        );

        filteredBooks = new FilteredList<>(masterBooks, p -> true);
        tblBooks.setItems(filteredBooks);

        txtSearch.textProperty().addListener((obs, oldVal, newVal) -> applyFilters());
        cmbFilterCategory.valueProperty().addListener((obs, oldVal, newVal) -> applyFilters());

        tblBooks.getSelectionModel().selectedItemProperty().addListener((obs, oldBook, selected) -> {
            if (selected != null) {
                populateForm(selected);
            }
        });
    }

    private void applyFilters() {
        String query = txtSearch.getText() == null ? "" : txtSearch.getText().trim().toLowerCase();
        String category = cmbFilterCategory.getValue();

        filteredBooks.setPredicate(book -> {
            boolean matchesCategory = category == null || "All".equals(category)
                    || category.equalsIgnoreCase(book.getCategory());
            if (!matchesCategory) {
                return false;
            }
            if (query.isEmpty()) {
                return true;
            }
            return book.getTitle().toLowerCase().contains(query)
                    || book.getAuthor().toLowerCase().contains(query)
                    || book.getIsbn().toLowerCase().contains(query);
        });
    }

    private void populateForm(Book book) {
        txtEditTitle.setText(book.getTitle());
        txtEditAuthor.setText(book.getAuthor());
        txtEditIsbn.setText(book.getIsbn());
        cmbEditCategory.setValue(book.getCategory());
        txtEditCopies.setText(String.valueOf(book.getCopies()));
        lblStatus.setText("Editing: " + book.getTitle());
    }

    @FXML
    private void handleUpdateBook() {
        int selectedIndex = tblBooks.getSelectionModel().getSelectedIndex();
        Book selected = tblBooks.getSelectionModel().getSelectedItem();
        if (selected == null || selectedIndex < 0) {
            setError("Update කරන්න book එකක් select කරන්න.");
            return;
        }

        String title = txtEditTitle.getText().trim();
        String author = txtEditAuthor.getText().trim();
        String isbn = txtEditIsbn.getText().trim();
        String category = cmbEditCategory.getValue();
        String copiesText = txtEditCopies.getText().trim();

        if (title.isEmpty() || author.isEmpty() || isbn.isEmpty() || category == null || copiesText.isEmpty()) {
            setError("සියලුම fields පුරවන්න.");
            return;
        }

        int copies;
        try {
            copies = Integer.parseInt(copiesText);
            if (copies < 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            setError("Copies සඳහා 0 හෝ ඊට වැඩි සංඛ්‍යාවක් දාන්න.");
            return;
        }

        int masterIndex = masterBooks.indexOf(selected);
        if (masterIndex >= 0) {
            masterBooks.set(masterIndex, new Book(title, author, isbn, category, copies));
            tblBooks.getSelectionModel().select(masterIndex);
            lblStatus.setStyle("-fx-text-fill: #15803d;");
            lblStatus.setText("Book එක update වුණා.");
        }
    }

    @FXML
    private void handleDeleteBook() {
        Book selected = tblBooks.getSelectionModel().getSelectedItem();
        if (selected == null) {
            setError("Delete කරන්න book එකක් select කරන්න.");
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirm Delete");
        confirm.setHeaderText(null);
        confirm.setContentText("\"" + selected.getTitle() + "\" delete කරන්නද?");
        Optional<ButtonType> result = confirm.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.OK) {
            masterBooks.remove(selected);
            handleClearSelection();
            lblStatus.setStyle("-fx-text-fill: #15803d;");
            lblStatus.setText("Book එක delete වුණා.");
        }
    }

    @FXML
    private void handleResetFilter() {
        txtSearch.clear();
        cmbFilterCategory.getSelectionModel().selectFirst();
    }

    @FXML
    private void handleClearSelection() {
        tblBooks.getSelectionModel().clearSelection();
        txtEditTitle.clear();
        txtEditAuthor.clear();
        txtEditIsbn.clear();
        cmbEditCategory.getSelectionModel().clearSelection();
        txtEditCopies.clear();
        lblStatus.setStyle("-fx-text-fill: #475569;");
        lblStatus.setText("Select a row to edit or delete.");
    }

    private void setError(String msg) {
        lblStatus.setStyle("-fx-text-fill: #dc2626;");
        lblStatus.setText(msg);
    }
}