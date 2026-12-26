package basics;

/*
Write a Java program that takes two numbers as input and displays the product of two numbers.
Test Data:
Input first number: 25
Input second number: 5
Expected Output :
25 x 5 = 125
*/

import java.util.Scanner;

public class Question005 {
    public static void main(String[] args) {
        int first, second;
        Scanner input = new Scanner(System.in);
        System.out.print("Input first number: ");
        first = input.nextInt();
        System.out.print("Input second number: ");
        second = input.nextInt();
        int product = first * second;
        System.out.println(product);
    }
}
