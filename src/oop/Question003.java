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