package basics;

/*
Write a Java program to swap two variables.
*/

public class Question015 {
    public static void main(String[] args) {
        int a = 23;
        int b = 44;
        System.out.printf("Before swap: a = %d, b = %d", a, b);
        System.out.println();

        int t = a;
        a = b;
        b = t;
        System.out.printf("After swap: a = %d, b = %d", a, b);
    }
}
