package Exercise2;

/**
 * Node.java
 * Your Name:        Hanife Büşra Oğuz
 * Your Student ID:  240444012
 * Your Date:        16.11.2026
 */

public class Node {

    String customerName;
    Node next;

    public Node(String customerName) {

        //Store the customer's name.
        this.customerName=customerName;

        // Step 2: Initialize the next pointer as null.
        next=null;
    }
}