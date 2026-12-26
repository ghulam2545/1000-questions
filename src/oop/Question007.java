package oop;

/*
Write a Java program to create a class called Point with instance variables x and y. Implement overloaded constructors:Learn to Code
One constructor takes int parameters.
Another constructor takes double parameters.
Print the values of the variables for each constructor.
*/

public class Question007 {
    public static void main(String[] args) {
        Point p1 = new Point();
        Point p2 = new Point(23, 77);
        Point p3 = new Point(11.2, 80.9);
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);
    }
}