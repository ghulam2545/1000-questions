package oop;

/*
Write a Java program to create a class called Student with instance variables studentId, studentName, and grade. Implement a default constructor and a parameterized constructor that takes all three instance variables. Use constructor chaining to initialize the variables. Print the values of the variables.
*/

public class Question004 {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student("1234", "Arun Ray", 'C');
        System.out.println(s1);
        System.out.println(s2);
    }
}