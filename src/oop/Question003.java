package oop;

/*
Write a Java program to create a class called "Book" with instance variables title, author, and price. Implement a default constructor and two parameterized constructors:

One constructor takes title and author as parameters.
The other constructor takes title, author, and price as parameters.
Print the values of the variables for each constructor.
*/

public class Question003 {
    public static void main(String[] args) {
        Book b1 = new Book();
        Book b2 = new Book("Harry Potter", "JK Rowling");
        Book b3 = new Book("The Concept of Physics", "HC Hover", 350.0f);
        System.out.println(b1);
        System.out.println(b2);
        System.out.println(b3);
    }
}

final class Book {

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