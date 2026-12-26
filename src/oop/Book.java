package oop;

public final class Book {

    private final String title;
    private final String author;
    private final float price;

    public Book() {
        this.title = "";
        this.author = "";
        this.price = 0.0f;
    }

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.price = 0.0f;
    }

    public Book(String title, String author, float price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    @Override
    public String toString() {
        return String.format("[Title: %s, Author: %s, Price: %.2f]", title, author, price);
    }
}
