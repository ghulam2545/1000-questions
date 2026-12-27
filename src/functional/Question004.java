package functional;

/*
Given a list of employee names:
List<String> employees =
    Arrays.asList("Aman", "Rahul", "Priya", "Ghulam");
Perform the following:
- Use Consumer<String> to print each employee's name in uppercase.
- Use Function<String, Integer> to calculate the length of each name.
- Display the name and its length.
*/

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

public class Question004 {
    public static void main(String[] args) {
        List<String> employees = Arrays.asList("Aman", "Rahul", "Priya", "Ghulam");

        // 1
        Consumer<String> upperCase = (name) -> System.out.printf("%s ", name.toUpperCase());
        employees.forEach(upperCase);
        System.out.println();

        // 2
        Function<String, Integer> lengthCalculator = String::length;
        employees.forEach(employee -> System.out.printf("%s, %d\n", employee, lengthCalculator.apply(employee)));
    }
}