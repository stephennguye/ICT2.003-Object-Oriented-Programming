package Labwork3.lw3_submission;

public class Employee {
    private String id;
    private String name;
    private String department;
    private double basicSalary;
    private double extraSalary;

    public Employee(String id, String name, String department, double basicSalary, double extraSalary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.basicSalary = basicSalary;
        this.extraSalary = extraSalary;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public double getBasicSalary() { return basicSalary; }
    public double getExtraSalary() { return extraSalary; }

    public double getIncome() {
        return basicSalary + extraSalary * 2.5;
    }

    @Override
    public String toString() {
        return id + "," + name + "," + department + "," + basicSalary + "," + extraSalary;
    }

    public static Employee fromString(String line) {
        String[] parts = line.split(",");
        return new Employee(
            parts[0], parts[1], parts[2],
            Double.parseDouble(parts[3]),
            Double.parseDouble(parts[4])
        );
    }
}
