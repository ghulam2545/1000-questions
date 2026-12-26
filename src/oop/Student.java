package oop;

public final class Student {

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
