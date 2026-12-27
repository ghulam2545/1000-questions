package functional;

/*
 */

import java.util.*;
import java.util.stream.Collectors;

public class Question008 {
    public static void main(String[] args) {

        Employee[] employees = {
                new Employee(101, "Aman", "IT", 55000),
                new Employee(102, "Priya", "HR", 45000),
                new Employee(103, "Rahul", "Finance", 60000),
                new Employee(104, "Sneha", "Marketing", 50000),
                new Employee(105, "Arjun", "Sales", 48000),
                new Employee(106, "Neha", "Engineering", 70000),
                new Employee(107, "Vikas", "IT", 52000),
                new Employee(108, "Anjali", "Customer Support", 40000)
        };

        System.out.println("Find employees earning more than ₹50,000.");
        Arrays.stream(employees)
                .filter(e -> e.salary > 50000)
                .forEach(System.out::println);

        System.out.println("Find employees belonging to the IT department.");
        Arrays.stream(employees)
                .filter(e -> e.department.equalsIgnoreCase("IT"))
                .forEach(System.out::println);

        System.out.println("Sort employees by salary in descending order.");
        Arrays.stream(employees)
                .sorted(Comparator.comparingDouble((Employee e) -> e.salary).reversed())
                .forEach(System.out::println);

        System.out.println("Find the employee with the highest salary.");
        Arrays.stream(employees)
                .max(Comparator.comparingDouble((Employee e) -> e.salary))
                .ifPresent(System.out::println);

        System.out.println("Group employees by department.");
        Map<String, List<Employee>> collector = Arrays.stream(employees)
                .collect(Collectors.groupingBy(e -> e.department));
        collector.forEach((department, employeeList) -> {
            System.out.println("\nDepartment: " + department);
            employeeList.forEach(System.out::println);
        });

    }
}

final class Employee {
    int id;
    String name;
    String department;
    double salary;

    Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return id + " | " + name + " | " + department + " | " + salary;
    }
}