public class Employee {
    // Attributes
    private String employeeID;
    private String name;
    private double hourlyWage;
    private double hoursWorked;

    // Constructor
    public Employee(String employeeID, String name, double hourlyWage, double hoursWorked) {
        this.employeeID = employeeID;
        this.name = name;
        this.hourlyWage = hourlyWage;
        this.hoursWorked = hoursWorked;
    }

    // Method to calculate monthly salary
    public double calculateSalary() {
        return hourlyWage * hoursWorked;
    }

    // Method to display employee details
    public void displayEmployeeDetails() {
        System.out.println("Employee ID: " + employeeID);
        System.out.println("Name: " + name);
        System.out.println("Hourly Wage: $" + hourlyWage);
        System.out.println("Hours Worked: " + hoursWorked);
        System.out.println("Monthly Salary: $" + calculateSalary());
        System.out.println();
    }

    public static void main(String[] args) {
        Employee emp = new Employee("E001", "John Doe", 25.0, 160);
        emp.displayEmployeeDetails();
    }
}
