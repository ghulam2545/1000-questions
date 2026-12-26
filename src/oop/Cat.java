package oop;

public final class Cat {

    private final String name;
    private final int age;

    public Cat() {
        this.name = "Unknown";
        this.age = 0;
    }

    @Override
    public String toString() {
        return String.format("[name: %s, age: %d]", this.name, this.age);
    }
}
