package Labwork3.lw3_submission;
import java.io.*;
import java.util.*;

public class EmployeeManager {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();

        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter number of employees: ");
            int n = sc.nextInt();
            sc.nextLine(); 

            for (int i = 0; i < n; i++) {
                System.out.println("\nEnter details for employee " + (i + 1) + ":");
                System.out.print("Employee ID: ");
                String id = sc.nextLine();
                System.out.print("Full Name: ");
                String name = sc.nextLine();
                System.out.print("Department: ");
                String dept = sc.nextLine();
                System.out.print("Basic Salary: ");
                double basic = sc.nextDouble();
                System.out.print("Extra Salary: ");
                double extra = sc.nextDouble();
                sc.nextLine(); 

                employees.add(new Employee(id, name, dept, basic, extra));
            }
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter("employees.txt"))) {
            for (Employee e : employees) {
                writer.println(e.toString());
            }
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }

        List<Employee> loadedEmployees = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("employees.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                loadedEmployees.add(Employee.fromString(line));
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        // Print out with income
        System.out.println("\nEmployee Information with Income:");
        for (Employee e : loadedEmployees) {
            System.out.println("ID: " + e.getId() +
                               ", Name: " + e.getName() +
                               ", Department: " + e.getDepartment() +
                               ", Income: " + e.getIncome());
        }
    }
}
