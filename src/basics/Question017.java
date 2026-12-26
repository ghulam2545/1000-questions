package basics;

/*
Write a Java program to convert an integer number to a binary number.
Input Data:
Input a Decimal Number : 5
Expected Output
Binary number is: 101
*/

import java.util.Scanner;

public class Question017 {
    public static void main(String[] args) {
        int num;
        Scanner sc = new Scanner(System.in);
        System.out.print("Input a decimal number: ");
        num = sc.nextInt();
        sc.close();

        for (int j = 1; j <= num; j++) {
            new Question017().decimalToBinary(j);
        }
    }

    public void decimalToBinary(int num) {
        StringBuilder sb = new StringBuilder();
        while (num > 0) {
            int digit = num % 2;
            num /= 2;
            sb.append(digit);
        }
        sb.reverse();
        System.out.println(sb);
    }
}
