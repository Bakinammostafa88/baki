
import java.util.Scanner;

class Employee {
    // a) Private instance variables
    private String employeeName;
    private int employeeID;
    private double salary;

    // b) Unparameterized constructor
    public Employee() {
        this.employeeName = "";
        this.employeeID = 0;
        this.salary = 0.0;
    }

    // b) Parameterized constructor
    public Employee(String employeeName, int employeeID, double salary) {
        this.employeeName = employeeName;
        this.employeeID = employeeID;
        this.salary = salary;
    }

    // c) Increase salary by a given percentage
    public void increaseSalary(double percentage) {
        this.salary += this.salary * (percentage / 100.0);
    }

    // d) Check if salary is greater than 10000
    public boolean isHighSalary() {
        return this.salary > 10000;
    }

    // e) Accessor (getter) methods
    public String getEmployeeName() {
        return employeeName;
    }

    public int getEmployeeID() {
        return employeeID;
    }

    public double getSalary() {
        return salary;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // f) Read number of employees and create array
        System.out.print("Enter the number of employees: ");
        int n = input.nextInt();
        Employee[] employees = new Employee[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Employee " + (i + 1) + ":");
            input.nextLine(); // Clear newline buffer

            System.out.print("Name: ");
            String name = input.nextLine();

            System.out.print("ID: ");
            int id = input.nextInt();

            System.out.print("Salary: ");
            double salary = input.nextDouble();

            employees[i] = new Employee(name, id, salary);
        }

        // Increase the salary of one employee (e.g., the first employee)
        if (n > 0) {
            System.out.print("\nEnter percentage increase for " + employees[0].getEmployeeName() + ": ");
            double percentage = input.nextDouble();
            employees[0].increaseSalary(percentage);
        }

        // Display information for all employees
        System.out.println("\n--- Employee Information ---");
        for (int i = 0; i < n; i++) {
            System.out.println("Employee " + (i + 1) + ":");
            System.out.println("  Name: " + employees[i].getEmployeeName());
            System.out.println("  ID: " + employees[i].getEmployeeID());
            System.out.println("  Salary: " + employees[i].getSalary());
            System.out.println("  High Salary (> 10000): " + employees[i].isHighSalary());
        }

        input.close();
    }
}