package basics;

/*
Write a Java program that takes three numbers as input to calculate and print the average of the numbers.
*/

public class Question012 {
    public static void main(String[] args) {
        int first = 11;
        int second = 34;
        int third = 9;
        int total = first + second + third;
        int average = total / 3;
        System.out.println("The average is " + average);
    }
}
