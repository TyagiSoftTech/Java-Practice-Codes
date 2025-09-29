package p1.string;

import java.util.Arrays;
import java.util.List;

public class CountEmp {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee(1,"Dinesh","Java"),
                new Employee(2,"Divya","Java"),
                new Employee(3,"Ashish","Angular"),
                new Employee(4,"Renu","PHP"),
                new Employee(5,"Aman","Java"),
                new Employee(6,"Anjali","Java"),
                new Employee(7,"Rakesh","Java"),
                new Employee(8,"Ravi","Testing"),
                new Employee(9,"Rote","Tester"),
                new Employee(10,"Yogesh","Java")
        );

        //total java records
        long count = employees.stream()
                .filter(e -> e.getTech().equalsIgnoreCase("Java"))
                .count();
        System.out.println("All Java Records : "+count);

        //total java records with alphabets
        long counts = employees.stream()
                .filter(e -> e.getTech().equalsIgnoreCase("Java") && e.getName().startsWith("D"))
                .count();
        System.out.println("All Java Records with alphabets : "+counts);
    }
}
