package oop;

public final class Rectangle {

    private final int width;
    private final int height;

    public Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    // copy ctor
    public Rectangle(Rectangle other) {
        this.width = other.width;
        this.height = other.height;
    }

    @Override
    public String toString() {
        return String.format("[Width: %d, Height: %d]", width, height);
    }
}
