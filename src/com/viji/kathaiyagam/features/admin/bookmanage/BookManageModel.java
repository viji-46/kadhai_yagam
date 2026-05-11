package com.viji.kathaiyagam.features.admin.bookmanage;

import com.viji.kathaiyagam.data.dto.Book;
import com.viji.kathaiyagam.data.repository.BookStoreDB;

import java.util.List;

public class BookManageModel {

    private final BookManageView bookManageView;
    private final BookStoreDB db;

    public BookManageModel(BookManageView bookManageView) {
        this.bookManageView = bookManageView;
        this.db = BookStoreDB.getInstance();
    }

    public void fetchAllBooks() {
        bookManageView.showBooks(db.getAllBooks());
    }

    public void addBook(String title, String author, String genre, double price, int stock) {
        if (title == null || title.trim().isEmpty()) {
            bookManageView.showErrorMessage("Title cannot be empty.");
            return;
        }
        if (author == null || author.trim().isEmpty()) {
            bookManageView.showErrorMessage("Author cannot be empty.");
            return;
        }
        if (genre == null || genre.trim().isEmpty()) {
            bookManageView.showErrorMessage("Genre cannot be empty.");
            return;
        }
        if (price < 0) {
            bookManageView.showErrorMessage("Price cannot be negative.");
            return;
        }
        if (stock < 0) {
            bookManageView.showErrorMessage("Stock cannot be negative.");
            return;
        }

        Book created = db.addBook(title.trim(), author.trim(), genre.trim(), price, stock);
        bookManageView.showSuccessMessage("Book added successfully. ID: " + created.getBookId());
    }

    public void deleteBook(int bookId) {
        if (bookId <= 0) {
            bookManageView.showErrorMessage("Invalid book id.");
            return;
        }
        boolean deleted = db.deleteBookById(bookId);
        if (deleted) {
            bookManageView.showSuccessMessage("Book deleted successfully.");
        } else {
            bookManageView.showErrorMessage("Book not found for id: " + bookId);
        }
    }
}
