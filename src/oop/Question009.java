package oop;

import java.util.concurrent.ConcurrentHashMap;

/*
Write a Java program to create a class called "Counter" with a static variable count. Implement a constructor that increments count every time an object is created. Print the value of count after creating several objects.
*/

public class Question009 {
    public static void main(String[] args) {
        Counter c1 = new Counter();
        Counter c2 = new Counter();
        Counter c3 = new Counter();
        Counter c4 = new Counter();
    }
}

final class Counter {

    private static Integer counter = 0;

    public Counter() {
        counter++;
        System.out.println("Counter: " + counter);
    }
}