
package org.example.librarymanagmentui.model;

public class Book {
    private final String title;
    private final String author;
    private final String isbn;
    private final String category;
    private final int copies;

    public Book(String title, String author, String isbn, String category, int copies) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.category = category;
        this.copies = copies;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getIsbn() { return isbn; }
    public String getCategory() { return category; }
    public int getCopies() { return copies; }
}