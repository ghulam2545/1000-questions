package functional;

/*
Write a Java program to implement a lambda expression to check if a given string is empty.
*/

public class Question002 {
    public static void main(String[] args) {
        EmptyStringChecker checker = String::isEmpty;
        String a = "";
        String b = "NA";
        System.out.println(checker.check(a));
        System.out.println(checker.check(b));
    }
}

@FunctionalInterface
interface EmptyStringChecker {
    boolean check(String str);
}