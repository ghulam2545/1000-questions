package basics;

/*
Write a  Java program and compute the sum of an integer's digits.
Input Data:
Input an integer: 25
Expected Output
The sum of the digits is: 7
*/

import java.util.Scanner;

public class Question019 {
    public static void main(String[] args) {
        int num = 0;
        Scanner sc = new Scanner(System.in);
        System.out.print("Input a number: ");
        num = sc.nextInt();

        int sum = 0;
        while (num > 0) {
            int digit = num % 10;
            num /= 10;
            sum += digit;
        }
        System.out.println("The sum of digits is: " + sum);
    }
}
