package com.viji.kathaiyagam.features.admin.bookmanage;

import com.viji.kathaiyagam.data.dto.Book;
import com.viji.kathaiyagam.features.util.ConsoleInput;

import java.util.List;
import java.util.Scanner;

public class BookManageView {

    private final BookManageModel bookManageModel;
    private final Scanner scanner;

    public BookManageView() {
        this.bookManageModel = new BookManageModel(this);
        this.scanner = ConsoleInput.getConsoleInput();
    }

    public void init() {
        while (true) {
            System.out.println();
            System.out.println("Book Management");
            System.out.println("1. View all books");
            System.out.println("2. Add a new book");
            System.out.println("3. Delete a book");
            System.out.println("4. Back");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    bookManageModel.fetchAllBooks();
                    break;
                case "2":
                    addBookFlow();
                    break;
                case "3":
                    deleteBookFlow();
                    break;
                case "4":
                    return;
                default:
                    showErrorMessage("Invalid option. Please try again.");
            }
        }
    }

    private void addBookFlow() {
        System.out.print("Enter title: ");
        String title = scanner.nextLine();
        System.out.print("Enter author: ");
        String author = scanner.nextLine();
        System.out.print("Enter genre: ");
        String genre = scanner.nextLine();
        double price = promptPositiveDouble("Enter price: ");
        int stock = promptNonNegativeInt("Enter stock quantity: ");

        bookManageModel.addBook(title, author, genre, price, stock);
    }

    private void deleteBookFlow() {
        int bookId = promptNonNegativeInt("Enter book id to delete: ");
        bookManageModel.deleteBook(bookId);
    }

    private double promptPositiveDouble(String label) {
        while (true) {
            System.out.print(label);
            String raw = scanner.nextLine();
            try {
                return Double.parseDouble(raw.trim());
            } catch (NumberFormatException e) {
                showErrorMessage("Please enter a valid number.");
            }
        }
    }

    private int promptNonNegativeInt(String label) {
        while (true) {
            System.out.print(label);
            String raw = scanner.nextLine();
            try {
                return Integer.parseInt(raw.trim());
            } catch (NumberFormatException e) {
                showErrorMessage("Please enter a valid integer.");
            }
        }
    }

    void showBooks(List<Book> books) {
        if (books.isEmpty()) {
            System.out.println("No books found.");
            return;
        }
        System.out.println("Books:");
        for (Book book : books) {
            System.out.println(book);
        }
    }

    void showSuccessMessage(String message) {
        System.out.println(message);
    }

    void showErrorMessage(String message) {
        System.out.println(message);
    }
}
