package oop;

/*
Write a Java program to create an outer class called University with a static nested class Department. The Department class should have a method "displayInfo()" that prints the department name and the number of faculty members. Instantiate the Department class from the main method and call the "displayInfo()" method.
*/

public class Question013 {
    public static void main(String[] args) {
        var d1 = new University.Department();
        var d2 = new University.Department("EECD", 23);
        d1.displayInfo();
        d2.displayInfo();
    }
}

final class University {

    public static final class Department {

        private final String name;
        private final Integer numberOfFaculty;

        public Department() {
            this("", 0);
        }

        public Department(String name, Integer numberOfFaculty) {
            this.name = name;
            this.numberOfFaculty = numberOfFaculty;
        }

        public void displayInfo() {
            System.out.printf("[name: %s, numberOfFaculty: %d]\n", name, numberOfFaculty);
        }
    }
}