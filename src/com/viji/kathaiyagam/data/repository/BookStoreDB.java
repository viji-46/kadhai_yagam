package com.viji.kathaiyagam.data.repository;

import com.viji.kathaiyagam.data.dto.Book;
import com.viji.kathaiyagam.data.dto.Order;
import com.viji.kathaiyagam.data.dto.User;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

public class BookStoreDB {

    private static final BookStoreDB INSTANCE = new BookStoreDB();

    private final List<User> users = new ArrayList<>();
    private final List<Book> books = new ArrayList<>();
    private final List<Order> orders = new ArrayList<>();
    private int nextUserId = 1;
    private int nextBookId = 1;
    private int nextOrderId = 1;

    private BookStoreDB() {
    }

    public static BookStoreDB getInstance() {
        return INSTANCE;
    }

    public boolean isFirstUser() {
        return users.isEmpty();
    }

    public boolean emailExists(String email) {
        if (email == null) {
            return false;
        }
        String normalized = email.trim().toLowerCase(Locale.ROOT);
        for (User user : users) {
            if (user.getEmail() != null && user.getEmail().trim().toLowerCase(Locale.ROOT).equals(normalized)) {
                return true;
            }
        }
        return false;
    }

    public User addUser(String userName, String email, String password, String address, String phoneNum) {
        User user = new User();
        user.setUserId(nextUserId++);
        user.setUserName(userName);
        user.setEmail(email);
        user.setPassword(password);
        user.setAddress(address);
        user.setPhoneNum(phoneNum);
        user.setRole(isFirstUser() ? User.Role.ADMIN : User.Role.CUSTOMER);
        users.add(user);
        return user;
    }

    public Optional<User> authenticate(String email, String password) {
        if (email == null || password == null) {
            return Optional.empty();
        }
        String normalized = email.trim().toLowerCase(Locale.ROOT);
        for (User user : users) {
            String savedEmail = user.getEmail() == null ? "" : user.getEmail().trim().toLowerCase(Locale.ROOT);
            if (savedEmail.equals(normalized) && password.equals(user.getPassword())) {
                return Optional.of(user);
            }
        }
        return Optional.empty();
    }

    public List<Book> getAllBooks() {
        return Collections.unmodifiableList(books);
    }

    public List<Book> searchBooks(String query) {
        if (query == null || query.trim().isEmpty()) {
            return getAllBooks();
        }
        String normalized = query.trim().toLowerCase(Locale.ROOT);
        List<Book> result = new ArrayList<>();
        for (Book book : books) {
            boolean matchedTitle = book.getTitle() != null
                    && book.getTitle().toLowerCase(Locale.ROOT).contains(normalized);
            boolean matchedAuthor = book.getAuthorName() != null
                    && book.getAuthorName().toLowerCase(Locale.ROOT).contains(normalized);
            boolean matchedGenre = book.getGenre() != null
                    && book.getGenre().toLowerCase(Locale.ROOT).contains(normalized);
            if (matchedTitle || matchedAuthor || matchedGenre) {
                result.add(book);
            }
        }
        return result;
    }

    public Book addBook(String title, String authorName, String genre, double price, int stockQuantity) {
        Book book = new Book();
        book.setBookId(nextBookId++);
        book.setTitle(title);
        book.setAuthorName(authorName);
        book.setGenre(genre);
        book.setPrice(price);
        book.setStockQuantity(stockQuantity);
        books.add(book);
        return book;
    }

    public Optional<Book> getBookById(int bookId) {
        for (Book book : books) {
            if (book.getBookId() == bookId) {
                return Optional.of(book);
            }
        }
        return Optional.empty();
    }

    public boolean deleteBookById(int bookId) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getBookId() == bookId) {
                books.remove(i);
                return true;
            }
        }
        return false;
    }

    public List<Order> getOrdersByUserId(int userId) {
        List<Order> result = new ArrayList<>();
        for (Order order : orders) {
            if (order.getUserId() == userId) {
                result.add(order);
            }
        }
        return result;
    }

    public List<Order> getAllOrders() {
        return Collections.unmodifiableList(orders);
    }

    public Order addOrder(int userId, int bookId, int quantity, double totalPrice) {
        Order order = new Order();
        order.setOrderId(nextOrderId++);
        order.setUserId(userId);
        order.setBookId(bookId);
        order.setQuantity(quantity);
        order.setTotalPrice(totalPrice);
        order.setOrderDateTime(java.time.LocalDate.now());
        order.setOrderStatus(Order.OrderStatus.PENDING);
        orders.add(order);
        return order;
    }

    public Order placeOrder(int userId, int bookId, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity should be greater than zero.");
        }
        Book book = getBookById(bookId)
                .orElseThrow(() -> new IllegalArgumentException("Book not found for id: " + bookId));
        if (book.getStockQuantity() < quantity) {
            throw new IllegalStateException("Requested quantity not available. Current stock: " + book.getStockQuantity());
        }
        book.setStockQuantity(book.getStockQuantity() - quantity);
        double totalPrice = quantity * book.getPrice();
        return addOrder(userId, bookId, quantity, totalPrice);
    }

    public void updateOrderStatus(int orderId, Order.OrderStatus newStatus) {
        for (Order order : orders) {
            if (order.getOrderId() == orderId) {
                order.setOrderStatus(newStatus);
                return;
            }
        }
        throw new IllegalArgumentException("Order not found for id: " + orderId);
    }
}
