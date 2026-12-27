package oop;

/*
Write a Java program to create an abstract class Animal with an abstract method called sound(). Create subclasses Lion and Tiger that extend the Animal class and implement the sound() method to make a specific sound for each animal.
*/

public class Question014 {
    public static void main(String[] args) {
        Animal lion = new Lion();
        Animal tiger = new Tiger();
        lion.sound();
        tiger.sound();
    }
}

abstract class Animal {
    public abstract void sound();
}

final class Lion extends Animal {
    @Override
    public void sound() {
        System.out.println("Lion making sound");
    }
}

final class Tiger extends Animal {
    @Override
    public void sound() {
        System.out.println("Tiger making sound");
    }
}