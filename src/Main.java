import java.util.Scanner;
public  class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please Enter the Price of the Item: ");

        double price = int.nextDouble();
        System.out.println("Please Enter the Quantity of the Item: ");

        double shippingCost;
        if  (price < 100) {
            shippingCost = 0
        }
        else{
            shippingCost = price * 0.02;
        }

        System.out.println("Your Shipping Cose is: " + shippingCost);
    }
}