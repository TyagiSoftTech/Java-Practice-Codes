package p1.string;

import java.util.Arrays;
import java.util.List;

public class FilterTechToEmp {

        public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee(1,"Dinesh","Java"),
                new Employee(2,"Ashish","Angular"),
                new Employee(3,"Renu","PHP"),
                new Employee(4,"Aman","Java"),
                new Employee(5,"Anjali","Java"),
                new Employee(6,"Rakesh","Java"),
                new Employee(7,"Ravi","Testing"),
                new Employee(8,"Rote","Tester"),
                new Employee(9,"Yogesh","Java")
        );


        List<Employee> emp = employees.stream()
                .filter(employee -> employee.getName().startsWith("A") && employee.getTech().equalsIgnoreCase("Java"))
                .toList();
        emp.forEach(System.out::println);

    }
}
