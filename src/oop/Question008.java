package oop;

import java.util.concurrent.ConcurrentHashMap;

/*
Write a Java program to create a class called Singleton that ensures only one instance of the class can be created. Implement a private constructor and a public static method to get the single instance of the class. Print a message indicating the creation of the instance.
*/

public class Question008 {
    public static void main(String[] args) {
        Singleton singleton = Singleton.getInstance();

        singleton.put("name", "Kevin");
        singleton.put("age", 26);

        String info = String.format(
                "name: %s, age: %s",
                singleton.get("name"),
                singleton.get("age")
        );

        System.out.println(info);
    }
}

final class Singleton {

    private final ConcurrentHashMap<String, Object> cache;
    private static final Singleton INSTANCE = new Singleton();

    private Singleton() {
        cache = new ConcurrentHashMap<>();
        System.out.println("Singleton instance created.");
    }

    public static Singleton getInstance() {
        return INSTANCE;
    }

    public void put(String key, Object value) {
        cache.put(key, value);
    }

    public Object get(String key) {
        return cache.get(key);
    }
}