package functional;

/*
Given:
List<Integer> numbers = Arrays.asList(
    12, 15, 20, 25, 30, 35, 40, 45, 50
);
Using Streams:
- Find all even numbers.
- Find all numbers greater than 25.
- Count numbers divisible by 5.
- Find the first number greater than 30.
*/

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;

public class Question005 {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(12, 15, 20, 25, 30, 35, 40, 45, 50);
        System.out.println("Find all even numbers.");
        numbers.stream().filter(elem -> elem % 2 == 0).forEach(System.out::println);

        System.out.println("Find all numbers greater than 25.");
        numbers.stream().filter(elem -> elem > 25).forEach(System.out::println);

        System.out.println("Count numbers divisible by 5.");
        long count = numbers.stream().filter(elem -> elem % 5 == 0).count();
        System.out.println(count);

        System.out.println("Find the first number greater than 30.");
        Optional<Integer> first = numbers.stream().filter(elem -> elem > 30).findFirst();
        first.ifPresent(System.out::println);
    }
}