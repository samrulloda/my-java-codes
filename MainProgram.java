
public class MainProgram {
    public static void main(String[] args) {
        // Create multiple Employee objects
        Employee employee1 = new Employee("E001", "Alice", 20.0, 160);
        Employee employee2 = new Employee("E002", "Bob", 18.5, 150);
        Employee employee3 = new Employee("E003", "Charlie", 22.0, 170);

        // Calculate and display details for each employee
        employee1.displayEmployeeDetails();
        employee2.displayEmployeeDetails();
        employee3.displayEmployeeDetails();
    }
}
