package functional;

/*
Given:
List<Integer> numbers = Arrays.asList(
    10, 30, 20, 10, 40, 30, 50, 20, 60
);
Using Streams:
- Remove duplicate elements.
- Sort in ascending order.
- Sort in descending order.
- Find the three largest distinct numbers.
*/

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Question007 {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(10, 30, 20, 10, 40, 30, 50, 20, 60);
        List<Integer> list = numbers.stream().distinct().toList();
        System.out.println(list);

        List<Integer> list1 = numbers.stream().sorted().toList();
        System.out.println(list1);

        List<Integer> list2 = numbers.stream().sorted(Collections.reverseOrder()).toList();
        System.out.println(list2);
    }
}