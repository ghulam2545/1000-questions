package functional;

/*
Given:
List<String> names = Arrays.asList(
    "aman", "rahul", "priya", "ghulam", "john"
);
Using map():
- Convert every name to uppercase.
- Find the length of each name.
- Create a new List containing the first character of every name.
- Convert all names into strings with the prefix "Hello ".
*/

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Question006 {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("aman", "rahul", "priya", "ghulam", "john");
        System.out.println("Convert every name to uppercase.");
        names.stream().map(String::toUpperCase).forEach(System.out::println);

        System.out.println("Find the length of each name.");
        names.stream().map(String::length).forEach(len -> System.out.printf("%d, ", len));
        System.out.println();

        System.out.println("Create a new List containing the first character of every name.");
        List<Character> list = names.stream().map(name -> name.charAt(0)).toList();
        System.out.println(list);

        System.out.println("Convert all names into strings with the prefix \"Hello \".");
        names.stream().map(name -> "Hello " + name).forEach(System.out::println);
    }
}