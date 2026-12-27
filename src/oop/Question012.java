package oop;

/*
Write a Java program to create an outer class called Computer with an inner class Processor. The Processor class should have a method "displayDetails()" that prints the details of the processor (e.g., brand and speed). Create an instance of Processor from the Computer class and call the "displayDetails()" method.
*/

public class Question012 {
    public static void main(String[] args) {
        var c = new Computer();

        var p1 = c.new Processor();
        p1.displayDetails();

        var p2 = c.new Processor("RTX", 44.5, 55.0);
        p2.displayDetails();
    }
}

final class Computer {

    public final class Processor {

        private final String brand;
        private final double price;
        private final double speed;

        public Processor() {
            this("", 0.0, 0.0);
        }

        public Processor(String brand, double price, double speed) {
            this.brand = brand;
            this.price = price;
            this.speed = speed;
        }

        public void displayDetails() {
            System.out.printf("brand: %s, price: %.2f, speed: %.2f%n", brand, price, speed);
        }
    }
}