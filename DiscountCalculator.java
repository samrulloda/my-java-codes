import java.util.Scanner;
public class DiscountCalculator {

    public static void main(String[]args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter the total purchase amount: PHP ");
        double totalAmount = scan.nextDouble();

        double discountRate;
        double discount;
        double totalPrice;

        if (totalAmount < 1000) {
            discountRate = 0.00;
        } else if (totalAmount >= 1000 && totalAmount <= 5000) {
            discountRate = 0.05;
        } else if (totalAmount >= 5001 && totalAmount <= 10000) {
            discountRate = 0.10;
        } else  {
            discountRate = 0.15;
        }

        discount = totalAmount * discountRate;
        totalPrice = totalAmount - discount;

        System.out.println("Discount applied: " + (discountRate * 100) +"%");
        System.out.println("Final price after discount: PHP " + totalPrice);
    }
}

//Grocery Store Discount Calculator (Using if-else)
//Problem Statement: A grocery store offers discounts based on the total purchase amount. 
//Write a program that calculates the final price after applying the appropriate discount based on the following rules:

//If the total purchase amount is less than 1,000 PHP, there is no discount.
//If the total purchase amount is between 1,000 PHP and 5,000 PHP, apply a 5% discount.
//If the total purchase amount is between 5,001 PHP and 10,000 PHP, apply a 10% discount.
//If the total purchase amount is more than 10,000 PHP, apply a 15% discount.
//The program should ask the user for the total purchase amount, calculate the final price after applying the discount, and display the discount and the final price.

//Steps:
//Use the Scanner class to input the total purchase amount.
//Use if-else statements to apply the correct discount based on the rules.
//Calculate and display the discount and the final price.