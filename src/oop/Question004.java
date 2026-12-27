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

final class Student {

    private final String studentId;
    private final String studentName;
    private final char grade;

    public Student() {
        this("", "", '\u0000');
    }

    public Student(String studentId, String studentName, char grade) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.grade = grade;
    }

    @Override
    public String toString() {
        return String.format("[Id: %s, Name: %s, Grade: %s]", studentId, studentName, grade);
    }
}