import java.util.Scanner;

public class MonthlyExpenses_SAL {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        double[] expenses = new double[12];
        
        System.out.println("Enter expenses for each month:");
        for (int i = 0; i < expenses.length; i++) {
            System.out.print("Enter expense for month " + (i + 1) + ": ");
            expenses[i] = scanner.nextDouble();
        }
        
        double sum = 0;
        for (int i = 0; i < expenses.length; i++) {
            sum += expenses[i];
        }
        double average = sum / expenses.length;
        
        double highest = expenses[0];
        double lowest = expenses[0];
        for (int i = 1; i < expenses.length; i++) {
            if (expenses[i] > highest) {
                highest = expenses[i];
            }
            if (expenses[i] < lowest) {
                lowest = expenses[i];
            }
        }
        

        System.out.println("\nSummary of Expenses:");
        System.out.printf("Average Expense: Php %.2f%n", average);
        System.out.println("Highest Expense: Php " + highest);
        System.out.println("Lowest Expense: Php " + lowest);
        

    }
}

//Project-Based Task (groups of 3)
//Design a program using arrays to record and analyze data, such as tracking monthly expenses. 
//The program should include functionalities to add data, find the highest and lowest values, and calculate the average.