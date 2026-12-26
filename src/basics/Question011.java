package basics;

/*
Write a Java program to print the area and perimeter of a circle.
Test  Data:
Radius = 7.5
Expected Output
Perimeter is = 47.12388980384689
Area is = 176.71458676442586
*/

public class Question011 {
    public static void main(String[] args) {
        float radius = 7.5f;
        double area = Math.PI * (double) radius * (double) radius;
        double perimeter = 2 * Math.PI * (double) radius;
        System.out.println("Perimeter is " + perimeter);
        System.out.println("Area is " + area);
    }
}
