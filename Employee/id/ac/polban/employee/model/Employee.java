package id.ac.polban.employee.model;

public class Employee {
    private int id;
    private String name;
    private Department department;
    private EmploymentType type;
    private double salary;

    public Employee(int id, String name, Department department, EmploymentType type, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.type = type;
        this.salary = salary;

        if (id < 0) {
            throw new IllegalArgumentException("id cannot be negative");
        }
        if (salary < 0.0) {
            throw new IllegalArgumentException("Salary cannot be less than 0.");
        }
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
        if (id < 0) {
            throw new IllegalArgumentException("id cannot be negative");
        }
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public Department getDepartment() {
        return department;
    }
    public void setDepartment(Department department) {
        this.department = department;
    }
    public EmploymentType getType() {
        return type;
    }
    public void setType(EmploymentType type) {
        this.type = type;
    }
    public double getSalary() {
        return salary;
    }
    public void setSalary(double salary) {
        this.salary = salary;
        if (salary < 0.0) {
            throw new IllegalArgumentException("Salary cannot be less than 0.");
        }
    }
    public static int countEmployee() {
        return EmploymentType.totalEmployee;
    }
}
