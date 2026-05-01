import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;
import java.util.Scanner;

public class RullodaInvoice_Modified {

    public static void main(String[] args) {

        System.out.print("\n\"Store your imagination\"" + "\n 221B Blecker Street" + "\n Upper East, New York City" );
        System.out.print("\n\t Item Name" + "\t\t Quantity" + "\tPrice");
        System.out.print("\n -----------------------------------------------------------");
        System.out.print("\n\t Fiction Book" + "\t\t 0" + "\t\t 20.50$");
        System.out.print("\n\t Horror Book" + "\t\t 0" + "\t\t 18.25$");
        System.out.println("\n\t Young Adult Book" + "\t 0" + "\t\t 15.00$");
        System.out.println("\n-----------------------------------------------------------");
        
        Scanner scan = new Scanner (System.in);

        System.out.print("Enter Store Name: ");
        String store= scan.nextLine();

        System.out.print("Enter Address: ");
        String address= scan.nextLine();

        System.out.print("Enter Item Names: ");
        String item= scan.nextLine();

        System.out.print("Enter Quantity: ");
        float quantity= scan.nextFloat();

        System.out.print("Enter Price: ");
        float price= scan.nextFloat();

        float totalAmount = quantity*price;

        System.out.print("Enter Discount Percentage (0 if no discount): ");
        float discountPercentage = scan.nextFloat();

        float discountAmount = 0;
        float totalAfterDiscount = totalAmount;

        if (discountPercentage > 0) {
            discountAmount = (discountPercentage / 100) * totalAmount;
            totalAfterDiscount = totalAmount - discountAmount;
        }

        scan.nextLine();
        System.out.println("Enter Payment Method (cash or credit card): ");
        String paymentMethod = scan.nextLine();

        String currentDate= new SimpleDateFormat ("MM/dd/yyyy").format(new Date());
        String transactionID= generateTransactionID();

        System.out.println("\n-----------------------------\n");
        System.out.println("Store Name: " + store);
        System.out.println("Address: " + address);
        System.out.println("Item Names: " + item);
        System.out.println("Quantity: " + quantity);
        System.out.println("Price: " + price);
        System.out.println("Total Amount (Before discount): " + totalAmount + "$");
        System.out.println("Thank you for shopping with us!");

        if (discountPercentage > 0) {
            System.out.println("Discount Amount: " + discountAmount + "$");
        } else {
            System.out.println("No discount applied.");
        }

        System.out.println("Final Total Amount Due: " + totalAfterDiscount + "$");
        System.out.println("\nPayment Method: " + paymentMethod);
        System.out.println("\nTransaction Date: " + currentDate);
        System.out.println("\nTransaction ID: " + transactionID);

        System.out.println("Thank you for shopping with us!");

        scan.close();
    }
    private static String generateTransactionID() {
    Random random=new Random();
    int transactionID=1000000 + random.nextInt(500000);
    return String.valueOf(transactionID);
    }
}

//Revised Instructions for Additional Modifications
//After completing the original task of creating a simple console-based invoice, you are encouraged to enhance or modify your code to explore 
// more programming concepts. You can either improve the existing program or create a new variation based on the ideas provided below. 
// Once modified, save your new version as a separate file and submit both versions.

//dditional Modification Ideas
// Add User Input:
// Modify your program to allow users to enter the store name, address, item names, quantities, and prices. 
// Use the Scanner class to capture user input.
// For example, prompt the user to input the number of items, then dynamically generate the itemized list based on the input.
// Implement Calculations:
// Add functionality to calculate the total amount due based on user-entered quantities and prices.
// Implement rounding to two decimal places for currency formatting.

// Enhance Formatting:
// Improve the formatting of the invoice using a combination of spaces and tabs to create a more visually appealing layout.
// Experiment with different ways to align text, such as using string formatting methods (String.format()).

// Include Discounts or Taxes:
// Add options to apply discounts or taxes to the total amount.
// Allow the user to enter a discount percentage or tax rate, and display the adjusted total amount.

// Create a Receipt Generator:
// Extend the program to function as a receipt generator for different types of transactions (e.g., cash, credit card).
// Include additional details, such as payment method, date, and transaction ID.

// Implement Error Handling:
// Add error handling to ensure valid inputs for quantities, prices, or other user inputs.
// Display appropriate error messages when invalid data is entered.

// Create an Enhanced Store Menu:
// Allow the user to choose from a predefined list of items with different prices.
// Include an option for the user to add multiple items to their cart and display the final invoice.

// Add a Loop for Multiple Invoices:
// Implement a loop that allows the program to generate multiple invoices without restarting.
// Include an option to exit the program after generating each invoice.