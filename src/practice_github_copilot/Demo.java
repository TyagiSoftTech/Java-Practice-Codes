package practice_github_copilot;

import java.util.Objects;

public class Demo {
    private int id;
    private String name;
    private double salary;
    private int age;

    public Demo(int id, String name, double salary, int age) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.age = age;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Demo demo = (Demo) o;
        return id == demo.id && Double.compare(salary, demo.salary) == 0 && Objects.equals(name, demo.name) && Objects.equals(age, demo.age);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, salary, age);
    }
}
