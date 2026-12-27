package functional;

/*
Write a Java program to implement a lambda expression to find the sum of two integers.
*/

public class Question001 {
    public static void main(String[] args) {
        int x = 25;
        int y = 10;

        Adder adder = (a, b) -> a + b;
        Multiplier multiplier = (a, b) -> a * b;
        int sum = adder.add(x, y);
        int mul = multiplier.multiply(x, y);
        System.out.println(sum);
        System.out.println(mul);
    }
}

@FunctionalInterface
interface Adder {
    int add(int a, int b);
}

@FunctionalInterface
interface Multiplier {
    int multiply(int a, int b);
}