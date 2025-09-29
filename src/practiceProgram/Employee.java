package practiceProgram;

public class Employee {

    private int empID;
    private String empName;
    private Department department;
    private double salary;

    public Employee(int empID, String empName, Department department, double salary) {
        this.empID = empID;
        this.empName = empName;
        this.department = department;
        this.salary = salary;
    }

    public int getEmpID() {
        return empID;
    }

    public void setEmpID(int empID) {
        this.empID = empID;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}
