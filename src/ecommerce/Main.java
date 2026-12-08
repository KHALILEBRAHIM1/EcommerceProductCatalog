package ecommerce;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        DoublyLinkedList list = new DoublyLinkedList();

        int choice;

        do {
            System.out.println("\n===== E-COMMERCE PRODUCT CATALOG =====");
            System.out.println("1. Add Product");
            System.out.println("2. Display All Products");
            System.out.println("3. Search Product");
            System.out.println("4. Display Products Backward");
            System.out.println("5. Insert Product at Front");
            System.out.println("6. Random Access");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            switch (choice) {

                case 1:
                case 5:

                    System.out.print("Enter Product ID: ");
                    int id = input.nextInt();
                    input.nextLine();

                    System.out.print("Enter Product Name: ");
                    String name = input.nextLine();

                    System.out.print("Enter Category: ");
                    String category = input.nextLine();

                    System.out.print("Enter Price: ");
                    double price = input.nextDouble();

                    System.out.print("Enter Quantity: ");
                    int quantity = input.nextInt();

                    Product product = new Product(
                        id, name, category, price, quantity
                    );

                    if (choice == 1) {
                        list.addProduct(product);
                    } else {
                        list.insertAtFront(product);
                    }

                    break;

                case 2:
                    System.out.println("\nProducts (Forward):");
                    list.displayForward();
                    break;

                case 3:
                    System.out.print("Enter Product ID to Search: ");
                    int searchId = input.nextInt();

                    list.searchProduct(searchId);
                    break;

                case 4:
                    System.out.println("\nProducts (Backward):");
                    list.displayBackward();
                    break;

                case 6:
                    System.out.print("Enter Index: ");
                    int index = input.nextInt();

                    Product found = list.getProductAtIndex(index);

                    if (found != null) {
                        System.out.println("Product Found:");
                        found.displayProduct();
                    } else {
                        System.out.println("Invalid Index!");
                    }

                    break;

                case 7:
                    System.out.println("Thank you for using E-Commerce Product Catalog!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 7);

        input.close();
    }
}