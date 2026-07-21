import model.Product;
import service.InventoryService;
import ui.Menu;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        Menu menu = new Menu();
        InventoryService inventory = new InventoryService();

        int choice;

        do {
            menu.displayMenu();
            choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Product ID: ");
                    int id = scanner.nextInt();

                    scanner.nextLine();

                    System.out.println("Product Name: ");
                    String name = scanner.nextLine();

                    System.out.println("Price: ");
                    double price = scanner.nextDouble();

                    System.out.println("Quantity: ");
                    int quantity = scanner.nextInt();

                    Product product = new Product(id, name, price, quantity);
                    inventory.addProduct(product);

                    break;

                case 2:
                    inventory.viewProducts();

                    break;

                case 0:
                    System.out.println("\nThank you for using Grocery Store Management System!");

                    break;

                default:
                    System.out.println("\nInvalid choice!");
            }
        } while (choice != 0);
        scanner.close();
    }
}
