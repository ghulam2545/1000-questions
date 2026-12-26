package oop;

/*
Write a Java program to create a class called Rectangle with instance variables length and width. Implement a parameterized constructor and a copy constructor that initializes a new object using the values of an existing object. Print the values of the variables.
*/

public class Question005 {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(200, 300);
        Rectangle r2 = new Rectangle(new Rectangle(100, 900));
        System.out.println(r1);
        System.out.println(r2);
    }
}