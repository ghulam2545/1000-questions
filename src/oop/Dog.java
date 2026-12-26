package oop;

public final class Dog {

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
