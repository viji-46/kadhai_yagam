package com.viji.kathaiyagam.features.customer.browsebooks;

import com.viji.kathaiyagam.data.dto.Book;
import com.viji.kathaiyagam.data.repository.BookStoreDB;

import java.util.List;

public class BrowseBooksModel {

    private final BookStoreDB db;

    public BrowseBooksModel(BrowseBooksView browseBooksView) {
        this.db = BookStoreDB.getInstance();
    }

    public List<Book> getAllBooks() {
        return db.getAllBooks();
    }

    public List<Book> searchBooks(String query) {
        return db.searchBooks(query);
    }
}
