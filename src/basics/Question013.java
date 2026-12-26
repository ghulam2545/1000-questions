package basics;

/*
Write a Java program to print the area and perimeter of a rectangle.
Test Data:
Width = 5.6 Height = 8.5

Expected Output
Area is 5.6 * 8.5 = 47.60
Perimeter is 2 * (5.6 + 8.5) = 28.20
*/

public class Question013 {
    public static void main(String[] args) {
        float width = 5.6f;
        float height = 8.5f;
        float area = width * height;
        float perimeter = 2 * (width + height);
        System.out.printf("Area is %.2f", area);
        System.out.println();
        System.out.printf("Perimeter is %.2f", perimeter);
    }
}
