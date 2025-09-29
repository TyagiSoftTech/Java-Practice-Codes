package practiceProgram;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FilterByDepartment {
    public static void main(String[] args) {
        List<Employee> employees = List.of(
                new Employee(1, "Alice", new Department(101, "HR"), 50000),
                new Employee(2, "Bob", new Department(102, "IT"), 60000),
                new Employee(3, "Charlie", new Department(101, "HR"), 55000),
                new Employee(4, "David", new Department(103, "Finance"), 70000)
        );
        // employee count by department
        Map<String, Long> employeeCountByDepartment = employees.stream()
                .collect(Collectors.groupingBy(
                        emp -> emp.getDepartment().getDeptName(),
                        Collectors.counting()
                ));
        System.out.println("Employee count by department:"+ employeeCountByDepartment);

        // Using Stream API to filter employees by department and collect them into a Map
        Map<String, List<Employee>> employeesByDepartment = employees.stream()
                .collect(Collectors.groupingBy(
                        emp -> emp.getDepartment().getDeptName(),
                        Collectors.toList()
                ));
        employeesByDepartment.forEach((deptName, empList) -> {
            System.out.println("Department: " + deptName);
            empList.forEach(emp -> System.out.println("Employee ID: " + emp.getEmpID() + ", Name: " + emp.getEmpName() + ", Salary: " + emp.getSalary()));
        });

        // Using Stream API to filter employees by department and highest salary
        Map<String, Employee> highestSalaryByDepartment = employees.stream()
                .collect(Collectors.groupingBy(
                        employee -> employee.getDepartment().getDeptName(),
                        Collectors.collectingAndThen(
                                Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary)),
                                empOpt -> empOpt.orElse(null)
                        )
                ));
        highestSalaryByDepartment.forEach((deptName, emp) -> {
            if (emp != null) {
                System.out.println("Department: " + deptName + ", Employee with highest salary: " + emp.getEmpName() + " (Salary: " + emp.getSalary() + ")");
            } else {
                System.out.println("Department: " + deptName + " has no employees.");
            }
        });
    }
}
