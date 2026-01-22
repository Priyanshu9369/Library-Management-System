package service;

import model.Book;
import java.util.ArrayList;
import java.util.List;

public class Library {

    private List<Book> books = new ArrayList<>();

    // Add book to library
    public void addBook(Book book) {
        books.add(book);
        System.out.println("✅ Book added successfully!");
    }

    // Issue book by ID
    public void issueBook(int bookId) {
        for (Book book : books) {
            if (book.getId() == bookId) {
                if (!book.isIssued()) {
                    book.setIssued(true);
                    System.out.println("📕 Book issued successfully!");
                } else {
                    System.out.println("❌ Book is already issued!");
                }
                return;
            }
        }
        System.out.println("❌ Book not found!");
    }

    // Return book by ID
    public void returnBook(int bookId) {
        for (Book book : books) {
            if (book.getId() == bookId) {
                if (book.isIssued()) {
                    book.setIssued(false);
                    System.out.println("🔁 Book returned successfully!");
                } else {
                    System.out.println("❌ Book was not issued!");
                }
                return;
            }
        }
        System.out.println("❌ Book not found!");
    }

    // Search book by title
    public void searchBook(String title) {
        boolean found = false;
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                System.out.println(book);
                found = true;
            }
        }
        if (!found) {
            System.out.println("❌ No book found with this title!");
        }
    }

    // Display all books
    public void showAllBooks() {
        if (books.isEmpty()) {
            System.out.println("📭 No books available in library!");
            return;
        }
        for (Book book : books) {
            System.out.println(book);
        }
    }
}
