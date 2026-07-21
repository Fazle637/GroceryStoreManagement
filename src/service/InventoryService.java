package service;

import model.Product;
import java.util.ArrayList;

public class InventoryService {
    private ArrayList<Product> products;

    public InventoryService() {
        products = new ArrayList<>();
    }

    public void addProduct(Product product){
        products.add(product);
        System.out.println("\n Product added successfully!");
    }

    public void viewProducts(){
        if (products.isEmpty()){
            System.out.println("\nNo peoducts available.");
        }

        System.out.println("\n===== PRODUCT LIST =====");

        for (Product product : products){
            System.out.println(product);
            System.out.println("---------------");
        }
    }
}
