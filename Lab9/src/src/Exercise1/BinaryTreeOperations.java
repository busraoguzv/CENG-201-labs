package Exercise1;

import java.util.Scanner;

public class BinaryTreeOperations {

    // Node class
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            left = null;
            right = null;
        }
    }

    // Insert a value into the Binary Tree.
    public static Node insert(Node root, int value) {
        if(root==null){
            root=new Node(value);
            return root;
        }
        if(value<root.data){
            root.left=insert(root.left,value);
        }else if(value>root.data){
            root.right=insert(root.right,value);
        }
        return root;
    }

    // Find the height of the binary tree.
    public static int height(Node root) {

        // Check whether the current node is null.
        // If it is null, return -1.
        if(root==null){
            return -1;
        }

        // Recursively calculate the height
        // of the left subtree.
        int left=height(root.left);

        // Step 3: Recursively calculate the height
        // of the right subtree.
        int right=height(root.right);


        // Find the maximum of the two heights.
        // Add 1 and return the result.
        return Math.max(left,right)+1;

    }

    // Interchange all left and right subtrees.
    public static void interchange(Node root) {

        // Check whether the current node is null.
        // If it is null, return.
        if(root==null){
            return;
        }

        // Swap the left and right children
        // of the current node.
        Node temp=root.left;
        root.left=root.right;
        root.right=temp;

        // Recursively interchange the left subtree.
        interchange(root.left);
        // Recursively interchange the right subtree.
        interchange(root.right);
    }

    // Implement Preorder Traversal.
    // Order: Root -> Left -> Right
    public static void preorder(Node root) {

        // Check whether the current node is null.
        // If it is null, return.
        if(root==null){
            return;
        }
        // Print the current node.
        System.out.print(root.data+" ");

        // Traverse the left subtree.
        preorder(root.left);

        // Traverse the right subtree.
        preorder(root.right);

    }

    // Implement Inorder Traversal.
    // Order: Left -> Root -> Right
    public static void inorder(Node root) {
        // Check whether the current node is null.
        // If it is null, return.
        if(root==null){
            return;
        }

        // Traverse the left subtree.
        inorder(root.left);

        // Print the current node.
        System.out.print(root.data+" ");

        // Traverse the right subtree.
        inorder(root.right);
    }

    // Implement Postorder Traversal.
    // Order: Left -> Right -> Root
    public static void postorder(Node root) {

        // Check whether the current node is null.
        // If it is null, return.
        if(root==null){
            return;
        }

        // Traverse the left subtree.
        postorder(root.left);

        // Traverse the right subtree.
        postorder(root.right);

        // Print the current node.
        System.out.print(root.data+" ");
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Node root = null;

        System.out.print("Enter number of nodes: ");
        int n = input.nextInt();

        System.out.println("Enter the node values:");

        for (int i = 0; i < n; i++) {
            int value = input.nextInt();
            root = insert(root, value);
        }

        System.out.println("\n--- Original Tree ---");

        System.out.print("Preorder: ");
        preorder(root);

        System.out.print("\nInorder: ");
        inorder(root);

        System.out.print("\nPostorder: ");
        postorder(root);

        System.out.println("\nHeight: " + height(root));

        // Interchange all left and right subtrees.
        interchange(root);

        System.out.println("\n--- Tree After Interchange ---");

        System.out.print("Preorder: ");
        preorder(root);

        System.out.print("\nInorder: ");
        inorder(root);

        System.out.print("\nPostorder: ");
        postorder(root);

        System.out.println("\nHeight: " + height(root));

        input.close();
    }
}