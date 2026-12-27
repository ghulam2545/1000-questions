package functional;

/*
Create a functional interface named NumberChecker with one method check() that accepts an integer and returns a boolean.
Implement it using a lambda to check whether a number is positive.
Test it with 10, -5, and 0.
*/

public class Question003 {
    public static void main(String[] args) {
        NumberChecker checker = (num) -> num >= 0;
        System.out.println(checker.check(0));
        System.out.println(checker.check(10));
        System.out.println(checker.check(-5));
    }
}

interface NumberChecker {
    boolean check(int number);
}