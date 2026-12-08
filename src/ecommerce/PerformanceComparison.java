package ecommerce;

public class PerformanceComparison {

    public static void main(String[] args) {

        final int SIZE = 5000;

        Product[] testData = new Product[SIZE];

        // Create Test Products
        for (int i = 0; i < SIZE; i++) {
            testData[i] = new Product(
                i, "Product" + i, "Test", 100.0, 1
            );
        }

        DoublyLinkedList doublyList = new DoublyLinkedList();
        ArrayListComparison arrayList = new ArrayListComparison();

        // Doubly Linked List - Insert at Front
        long start = System.nanoTime();

        for (int i = 0; i < SIZE; i++) {
            doublyList.insertAtFront(testData[i]);
        }

        long doublyInsertTime = System.nanoTime() - start;

        // ArrayList - Insert at Front
        start = System.nanoTime();

        for (int i = 0; i < SIZE; i++) {
            arrayList.insertAtFront(testData[i]);
        }

        long arrayInsertTime = System.nanoTime() - start;

        // Doubly Linked List - Random Access
        long checksum1 = 0;

        start = System.nanoTime();

        for (int i = 0; i < SIZE; i++) {
            int index = (i * 37) % SIZE;
            Product p = doublyList.getProductAtIndex(index);
            checksum1 += p.productId;
        }

        long doublyAccessTime = System.nanoTime() - start;

        // ArrayList - Random Access
        long checksum2 = 0;

        start = System.nanoTime();

        for (int i = 0; i < SIZE; i++) {
            int index = (i * 37) % SIZE;
            Product p = arrayList.getProductAtIndex(index);
            checksum2 += p.productId;
        }

        long arrayAccessTime = System.nanoTime() - start;

        // Display Results
        System.out.println("\n===== PERFORMANCE COMPARISON =====");

        System.out.println("Number of Products: " + SIZE);

        System.out.println("\nInsert at Front:");

        System.out.println("Doubly Linked List: "
                + doublyInsertTime / 1000000.0 + " ms");

        System.out.println("ArrayList: "
                + arrayInsertTime / 1000000.0 + " ms");

        System.out.println("\nRandom Access:");

        System.out.println("Doubly Linked List: "
                + doublyAccessTime / 1000000.0 + " ms");

        System.out.println("ArrayList: "
                + arrayAccessTime / 1000000.0 + " ms");

        System.out.println("\nChecksums: "
                + checksum1 + " | " + checksum2);
    }
}