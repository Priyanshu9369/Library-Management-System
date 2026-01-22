package model;

public class Book {

    private int id;
    private String title;
    private String author;
    private boolean isIssued;

    // Constructor
    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isIssued = false; // initially book is available
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isIssued() {
        return isIssued;
    }

    // Set issue status
    public void setIssued(boolean issued) {
        isIssued = issued;
    }

    // Display book details
    @Override
    public String toString() {
        return "Book ID: " + id +
               ", Title: " + title +
               ", Author: " + author +
               ", Status: " + (isIssued ? "Issued" : "Available");
    }
}
