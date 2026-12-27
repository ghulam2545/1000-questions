package oop;

/*
Write a Java program to create a class called "Initializer" with a static block that initializes a static variable 'initialValue' to 1000. Print the value of 'initialValue' before and after creating an instance of "Initializer".
*/

public class Question011 {
    public static void main(String[] args) {
        Initializer a1 = new Initializer();
        System.out.println(Initializer.initialValue);
        System.out.println(a1);
    }
}

final class Initializer {

    public static Integer initialValue;

    static {
        initialValue = 1000;
    }

    @Override
    public String toString() {
        return String.format("[value: %d]", initialValue);
    }
}