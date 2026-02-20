package id.ac.polban.employee.model;

public class EmploymentType {
    protected static int totalEmployee = 0;
    private String type;

    public EmploymentType(String type) {
        this.type = type;
        totalEmployee++;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
