import java.util.Scanner;

public class Order {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //Shows menu
        System.out.println("Menu Options:");
        System.out.println("(1) Cheese Salad");
        System.out.println("(2) Pepperoni Burger");
        System.out.println("(3) Caesar Pizza");

        // Asks for customers order
        String firstItem = "Cheese salad";
        String secondItem = "Pepperoni Burger";
        String thirdItem = "Caesar Pizza ";

        double firstItemPrice= 6.99;
        double secondItemPrice = 8.99;
        double thirdItemPrice = 7.99;

        int quantityFirstItem = 0;
        int quantitySecondItem = 0;
        int quantityThirdItem = 0;

        System.out.println("How many " + firstItem + " would you like? (up to 10): ");
        quantityFirstItem = scanner.nextInt();
        while (quantityFirstItem < 0 || quantityFirstItem > 10) {
            System.out.println("Please enter a number between 0 and 10");
            quantityFirstItem = scanner.nextInt();
        }
        System.out.println("How many " + secondItem + " would you like? (up to 10): ");
        quantitySecondItem = scanner.nextInt();
        while (quantitySecondItem < 0 || quantitySecondItem > 10) {
            System.out.println("Please enter a number between 0 and 10");
            quantitySecondItem = scanner.nextInt();
        }
        System.out.println("How many " + thirdItem + " would you like? (up to 10): ");
        quantityThirdItem = scanner.nextInt();
        while (quantityThirdItem < 0 || quantityThirdItem > 10) {
            System.out.println("Please enter a number between 0 and 10");
            quantityThirdItem = scanner.nextInt();
        }

        //Bill
        System.out.println("\n===== ORDER SUMMARY =====");

        double totalPrice1 = firstItemPrice * quantityFirstItem;
        double totalPrice2 = secondItemPrice * quantitySecondItem;
        double totalPrice3 = thirdItemPrice * quantityThirdItem;


        if (quantityFirstItem > 0){
            System.out.println(firstItem + " X " + quantityFirstItem + " = $" + totalPrice1);

        }
        if (quantitySecondItem > 0){
            System.out.println(secondItem + " X " + quantitySecondItem + " = $" + totalPrice2);
        }
        if (quantityThirdItem > 0){
            System.out.println(thirdItem + " X " + quantityThirdItem + " = $" + totalPrice3);
        }
        double totalPrice = totalPrice1 + totalPrice2 + totalPrice3;
        System.out.println("Total: " + "$" + totalPrice);


    }
}