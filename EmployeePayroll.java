public class EmployeePayroll {
    
    private String employeeID;
    private String name;
    private double hourlyWage;
    private double hoursWorked;

    public EmployeePayroll(String employeeID, String name, double hourlyWage, double hoursWorked) {
        this.employeeID = employeeID;
        this.name = name;
        this.hourlyWage = hourlyWage;
        this.hoursWorked = hoursWorked;
    }

    public double calculateSalary() {
        return hourlyWage * hoursWorked;
    }

    public void displayEmployeeDetails() {
        // Print individual employee details
        System.out.println("ID: " + employeeID);
        System.out.println("Name: " + name);
        System.out.println("Hourly Wage: " + hourlyWage);
        System.out.println("Hours Worked: " + hoursWorked);
        System.out.println(); // Extra line for separation
    }

    public static void main(String[] args) {
        // Create employee objects
        EmployeePayroll employee1 = new EmployeePayroll ("E001", "Alice Go", 15.0, 160);
        EmployeePayroll employee2 = new EmployeePayroll ("E002", "Bob Hann", 18.0, 150);

        // Display employee details
        System.out.println("Employee 1:");
        employee1.displayEmployeeDetails();

        System.out.println("Employee 2:");
        employee2.displayEmployeeDetails();

        System.out.println("Calculating salaries...");
        System.out.println("Employee Details:");
        System.out.printf("ID: %s, Name: %s, Wage: %.1f, Hours Worked: %.0f, Salary: %.1f%n",
                          employee1.employeeID, employee1.name, employee1.hourlyWage,
                          employee1.hoursWorked, employee1.calculateSalary());
        System.out.printf("ID: %s, Name: %s, Wage: %.1f, Hours Worked: %.0f, Salary: %.1f%n",
                          employee2.employeeID, employee2.name, employee2.hourlyWage,
                          employee2.hoursWorked, employee2.calculateSalary());
    }
}

//Objective:
//Create a system that manages employee payroll. Students will create a class for employees, store their data, and calculate their monthly salary.

//Instructions:
//Create a Class: Employee

//Attributes:
//String employeeID: Stores the employee’s ID.
//String name: Stores the employee's name.
//double hourlyWage: Stores the employee’s hourly wage.
//double hoursWorked: Stores the number of hours worked.
//Methods:
//Constructor: Initialize the employee’s ID, name, hourly wage, and hours worked.
//calculateSalary(): Calculate and return the monthly salary based on hours worked and hourly wage.
//displayEmployeeDetails(): Print the employee details (ID, name, hourly wage, hours worked, and salary).
//Main Program:
//Create multiple Employee objects.
//For each employee, calculate their monthly salary using the calculateSalary() method.
//Display the employee details and their calculated salary.