package com.viji.kathaiyagam.data.dto;

public class Book {
    // fields
    private int bookId;
    private String title;
    private String authorName;
    private String genre;
    private double price;
    private int stockQuantity;

    // constructor
    public Book(){}

    // getters
    public int getBookId()
    {
        return bookId;
    }
    public String getTitle()
    {
        return title;
    }
    public String getAuthorName()
    {
        return authorName;
    }
    public String getGenre()
    {
        return genre;
    }
    public double getPrice()
    {
        return price;
    }
    public int getStockQuantity()
    {
        return stockQuantity;
    }

    // Setters
    public void setBookId(int bookId)
    {
        this.bookId = bookId;
    }
    public void setTitle(String title)
    {
        this.title = title;
    }
    public void setAuthorName(String authorName)
    {
        this.authorName = authorName;
    }
    public void setGenre(String genre)
    {
        this.genre = genre;
    }
    public void setPrice(double price)
    {
        this.price = price;
    }
    public void setStockQuantity(int stockQuantity)
    {
        this.stockQuantity = stockQuantity;
    }

    // toString
    @Override
    public String toString() {
        return "Book{"
                + "bookId="      + bookId                +
                ", title='"      + title      + '\''     +
                ", authorName='" + authorName + '\''     +
                ", genre='"      + genre      + '\''     +
                ", price="       + price                 +
                ", stock="       + stockQuantity         +
                '}';
    }
}
