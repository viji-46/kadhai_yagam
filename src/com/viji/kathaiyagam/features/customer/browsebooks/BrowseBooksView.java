package com.viji.kathaiyagam.features.customer.browsebooks;

import com.viji.kathaiyagam.data.dto.Book;
import com.viji.kathaiyagam.features.util.ConsoleInput;

import java.util.List;
import java.util.Scanner;

public class BrowseBooksView {

    private final BrowseBooksModel browseBooksModel;
    private final Scanner scanner;

    public BrowseBooksView() {
        this.browseBooksModel = new BrowseBooksModel(this);
        this.scanner = ConsoleInput.getConsoleInput();
    }

    public void init() {
        while (true) {
            System.out.println();
            System.out.println("Browse Books");
            System.out.println("1. View all books");
            System.out.println("2. Search books");
            System.out.println("3. Back");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    showBooks(browseBooksModel.getAllBooks());
                    break;
                case "2":
                    searchFlow();
                    break;
                case "3":
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private void searchFlow() {
        System.out.print("Enter title/author/genre keyword: ");
        String query = scanner.nextLine();
        showBooks(browseBooksModel.searchBooks(query));
    }

    private void showBooks(List<Book> books) {
        if (books == null || books.isEmpty()) {
            System.out.println("No books found.");
            return;
        }
        System.out.println("Available books:");
        for (Book book : books) {
            System.out.println(book);
        }
    }
}
