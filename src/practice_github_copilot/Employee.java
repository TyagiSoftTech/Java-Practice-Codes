package practice_github_copilot;

import java.util.Comparator;
import java.util.List;

public class Employee {
    public static void main(String[] args) {
        List<Demo> demos = List.of(
                new Demo(1, "dinesh", 40000, 21),
                new Demo(1, "rahul", 50000, 25),
                new Demo(1, "raju", 45000, 19),
                new Demo(1, "ravi", 40000, 22)
        );
        Double secondHighestSalary = demos.stream()
                .map(Demo::getSalary).distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1).findFirst().orElse(0.0);

        System.out.println(secondHighestSalary);
    }
}
