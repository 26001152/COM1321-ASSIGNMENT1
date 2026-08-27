/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com1321.assignment1;

/**
 *
 * @author Ambani Netshirembe
 */

import java.util.ArrayList;
import java.util.Scanner;

public class Products {

     Scanner input = new Scanner(System.in);
     
    ArrayList<String[]> products = new ArrayList<>();

public void DisplayMenu() {

    Scanner input = new Scanner(System.in);

    System.out.println("BRIGHT FUTURE TECHNOLOGIES APPLICATION");
    System.out.println();
    System.out.println("Enter (1) to launch menu or any other key to exit");

    String start = input.nextLine();

    while (start.equals("1")) {

        System.out.println();
        System.out.println("Please select one of the following menu items:");
        System.out.println("(1) Capture a new product.");
        System.out.println("(2) Search for a product.");
        System.out.println("(3) Update a product.");
        System.out.println("(4) Delete a product.");
        System.out.println("(5) Print report.");
        System.out.println("(6) Exit Application.");

        System.out.print("Enter your choice: ");
        String choice = input.nextLine();

        if (choice.equals("1")) {
            CaptureProduct();
        } 
        else if (choice.equals("2")) {
            SearchProduct();
        }
        else if (choice.equals("3")) {
            UpdateProduct();
        }
        else if (choice.equals("4")) {
            DeleteProduct();
        }
        else if (choice.equals("5")) {
            PrintReport();
        }
        else if (choice.equals("6")) {
            ExitApplication();
        break;
        }

        System.out.println();
        System.out.println("Enter (1) to launch menu or any other key to exit");
        start = input.nextLine();
    }
}
        public void CaptureProduct() {

        Scanner input = new Scanner(System.in);

        System.out.println();
        System.out.println("CAPTURE A NEW PRODUCT");
        System.out.println();

        System.out.print("Enter the product code: ");
        String productCode = input.nextLine();

        System.out.print("Enter the product name: ");
        String productName = input.nextLine();

        System.out.println("Select the product category:");
        System.out.println("Desktop Computer - 1");
        System.out.println("Laptop - 2");
        System.out.println("Tablet - 3");
        System.out.println("Printer - 4");
        System.out.println("Gaming Console - 5");

        System.out.print("Product Category >> ");
        int category = input.nextInt();

          while (category < 1 || category > 5) {
              System.out.println("Invalid product category. Please enter a valid category.");
              System.out.print("Product Category >> ");
             
              category = input.nextInt();
          }
        String productCategory = "";

        if (category == 1) {
            productCategory = "Desktop Computer";
        } else if (category == 2) {
            productCategory = "Laptop";
        } else if (category == 3) {
            productCategory = "Tablet";
        } else if (category == 4) {
            productCategory = "Printer";
        } else if (category == 5) {
            productCategory = "Gaming Console";
        }

        System.out.print("Indicate the product warranty. Enter (1) for 6 months or any other key for 2 years. ");
        String warrantyChoice = input.next();

        String warranty;

        if (warrantyChoice.equals("1")) {
            warranty = "6 months";
        } else {
            warranty = "2 years";
        }

        System.out.print("Enter the price for " + productName + " >> ");
        double price = input.nextDouble();

        System.out.print("Enter the stock level for " + productName + " >> ");
        int stockLevel = input.nextInt();

        input.nextLine();

        System.out.print("Enter the supplier for " + productName + " >> ");
        String supplier = input.nextLine();

        String[] product = {
            productCode,
            productName,
            productCategory,
            warranty,
            String.valueOf(price),
            String.valueOf(stockLevel),
            supplier
        };

        products.add(product);

        System.out.println();
        System.out.println("Product details has been saved successfully !!!");
    }

    public void SearchProduct() {

    Scanner input = new Scanner(System.in);

    System.out.print("Enter the product code to search for: ");
    String searchCode = input.nextLine();

    boolean found = false;

    for (String[] product : products) {

        if (product[0].equalsIgnoreCase(searchCode)) {

            System.out.println("Product Code: " + product[0]);
            System.out.println("Product Name: " + product[1]);
            System.out.println("Product Category: " + product[2]);
            System.out.println("Product Warranty: " + product[3]);
            System.out.println("Product Price: " + product[4]);
            System.out.println("Product Stock Level: " + product[5]);
            System.out.println("Product Supplier: " + product[6]);

            found = true;
            break;
        }
    }

    if (!found) {
        System.out.println("Product cannot be located.");
    }
  }
  public void DeleteProduct() {

    Scanner input = new Scanner(System.in);

    System.out.print("Enter the product code to delete: ");
    String deleteCode = input.nextLine();

    boolean found = false;

    for (int i = 0; i < products.size(); i++) {

        if (products.get(i)[0].equalsIgnoreCase(deleteCode)) {

            System.out.print("Are you sure you want to delete this product? Enter (Y) to confirm or any other key to cancel: ");
            String confirm = input.nextLine();

            if (confirm.equalsIgnoreCase("Y")) {
                products.remove(i);
                System.out.println("Product deleted successfully.");
            } else {
                System.out.println("Product deletion cancelled.");
            }

            found = true;
            break;
        }
    }

    if (!found) {
        System.out.println("Product cannot be located.");
    }
  }
  public void UpdateProduct() {

    System.out.print("Please enter the product code to update: ");
    String updateCode = input.nextLine();

    for (String[] product : products) {

        if (product[0].equalsIgnoreCase(updateCode)) {

            System.out.print("Update the warranty? (y) Yes, (n) No ");
            String warrantyChoice = input.nextLine();

            if (warrantyChoice.equalsIgnoreCase("y")) {
                System.out.print("Enter the new warranty: ");
                String newWarranty = input.nextLine();
                product[3] = newWarranty;
            }

            System.out.print("Update the product price? (y) Yes, (n) No ");
            String priceChoice = input.nextLine();

            if (priceChoice.equalsIgnoreCase("y")) {
                System.out.print("Enter the new price for " + product[1] + " >> ");
                String newPrice = input.nextLine();
                product[4] = newPrice;
            }

            System.out.print("Update the stock level? (y) Yes, (n) No ");
            String stockChoice = input.nextLine();

            if (stockChoice.equalsIgnoreCase("y")) {
                System.out.print("Enter the new stock level for " + product[1] + " >> ");
                String newStock = input.nextLine();
                product[5] = newStock;
            }

            System.out.println("Product details have been updated successfully !!!");
            return;
        }
    }

    System.out.println("Product cannot be located.");
 }
     public void PrintReport() {

        System.out.println();
        System.out.println("EXTREME IT PRODUCTS - PRODUCT REPORT");
        System.out.println();

    for (String[] product : products) {

        System.out.println("PRODUCT CODE: " + product[0]);
        System.out.println("PRODUCT NAME: " + product[1]);
        System.out.println("PRODUCT CATEGORY: " + product[2]);
        System.out.println("PRODUCT WARRANTY: " + product[3]);
        System.out.println("PRODUCT PRICE: R" + product[4]);
        System.out.println("PRODUCT STOCK LEVEL: " + product[5]);
        System.out.println("PRODUCT SUPPLIER: " + product[6]);
        System.out.println();
    }

        System.out.println("Total products: " + products.size());
    }
   public void ExitApplication() {
    System.out.println("Thank you for using the application.");
  }  
}
