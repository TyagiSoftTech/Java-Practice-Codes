package practice1;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class EmployeeManager {
    public static void main(String[] args) {
        List<Employee> employees = List.of(
                new Employee(1, "Alice", 70000, "HR"),
                new Employee(2, "Bob", 80000, "Finance"),
                new Employee(3, "Charlie", 90000, "IT"),
                new Employee(4, "Dinesh", 80000, "IT"),
                new Employee(5, "David", 60000, "Marketing")
        );

        // Find the second-highest salary

        var secondHighest = employees.stream()
                .map(Employee::getSalary)
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst().orElse(0.0);
        System.out.println("Second highest salary: " + secondHighest);

        var secondHighestEmp = employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .skip(1)
                .findFirst()
                .orElse(null);
        if (secondHighestEmp != null) {
            System.out.println("Employee with second highest salary: " + secondHighestEmp.getName());
        } else {
            System.out.println("No employee found with second highest salary.");
        }

        // Count employees in each department
        var departmentCount = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));
        System.out.println("Employee count by department: " + departmentCount);

        // List employees in IT department
        var itEmployees = employees.stream()
                .filter(e -> "IT".equals(e.getDepartment()))
                .toList();
        System.out.println("Employees in IT department: " + itEmployees.stream().map(Employee::getName).toList());
        itEmployees.forEach(employee -> System.out.println("IT Department Employee: "+employee.getName()));
    }
}
