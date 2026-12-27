package oop;

/*
Write a Java program to create a class called Dog with instance variables name and color. Implement a parameterized constructor that takes name and color as parameters and initializes the instance variables. Print the values of the variables
*/

public class Question002 {
    public static void main(String[] args) {
        Dog dog = new Dog("Kelvin", "Brown");
        System.out.println(dog);
    }
}

final class Dog {

    private final String name;
    private final String color;

    public Dog(String name, String color) {
        this.name = name;
        this.color = color;
    }

    @Override
    public String toString() {
        return String.format("[name: %s, color: %s]", this.name, this.color);
    }
}