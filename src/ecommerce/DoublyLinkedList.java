package ecommerce;

public class DoublyLinkedList {

    // Node class
    class Node {
        Product data;
        Node previous;
        Node next;

        Node(Product data) {
            this.data = data;
            this.previous = null;
            this.next = null;
        }
    }

    Node head;
    Node tail;

    // Add Product at End
    public void addProduct(Product product) {

        Node newNode = new Node(product);

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.previous = tail;
            tail = newNode;
        }

        System.out.println("Product added successfully!");
    }

    // Insert Product at Front
    public void insertAtFront(Product product) {

        Node newNode = new Node(product);

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.next = head;
            head.previous = newNode;
            head = newNode;
        }


    }

    // Display Forward
    public void displayForward() {

        Node current = head;

        if (current == null) {
            System.out.println("No products available.");
            return;
        }

        while (current != null) {
            current.data.displayProduct();
            current = current.next;
        }
    }

    // Display Backward
    public void displayBackward() {

        Node current = tail;

        if (current == null) {
            System.out.println("No products available.");
            return;
        }

        while (current != null) {
            current.data.displayProduct();
            current = current.previous;
        }
    }

    // Random Access
    public Product getProductAtIndex(int index) {

        if (index < 0) {
            return null;
        }

        Node current = head;
        int count = 0;

        while (current != null) {

            if (count == index) {
                return current.data;
            }

            current = current.next;
            count++;
        }

        return null;
    }

    // Linear Search
    public void searchProduct(int id) {

        Node current = head;

        while (current != null) {

            if (current.data.productId == id) {
                System.out.println("Product Found:");
                current.data.displayProduct();
                return;
            }

            current = current.next;
        }

        System.out.println("Product not found.");
    }
}