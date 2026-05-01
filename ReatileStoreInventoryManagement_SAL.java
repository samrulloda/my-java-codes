import java.util.Scanner;
public class ReatileStoreInventoryManagement_SAL {
    public static void main (String[]args) {
        Scanner scanner= new Scanner (System.in);
        
        int[] stockLevels = new int[10];
        double[] prices = new double[10];
        
        System.out.println("Enter the stock levels for ten products: ");
        for (int i=0; i < stockLevels.length; i++) {
            System.out.print("Product " + (i + 1) + " stock: ");
            stockLevels[i] = scanner.nextInt();
        }
        System.out.println("\nEnter the prices for the ten products: ");
        for (int i = 0; i < prices.length; i++) {
            System.out.print("Product " + (i + 1) + " price: ");
            prices[i] = scanner.nextDouble();
        }
        
        double totalValue = 0;
        for (int i = 0; i < stockLevels.length;i++) {
            totalValue += stockLevels[i] * prices[i];
        }
        
        System.out.printf("\nTotal value of all items in stock: Php %.2f\n", totalValue);
        
        double aveValue = totalValue / stockLevels.length;
        double highestValue = stockLevels[0] * prices[0];
        double lowestValue = stockLevels[0] * prices [0];
        
        for (int i= 1; i < stockLevels.length; i++) {
            double productValue = stockLevels[i] * prices[i];
            if (productValue > highestValue) highestValue = productValue;
            if (productValue < lowestValue) lowestValue = productValue;
        }
        
        System.out.printf("Average value per product in stock: Php %.2f \n", aveValue);
        System.out.printf("Highest value per product in stock: Php %.2f \n",highestValue);
        System.out.printf("Lowest value per product in stock: Php %.2f \n", lowestValue);
    }
}
