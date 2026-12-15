package Exercise2;
import java.util.Scanner;

public class BinarySearchTree {
    static class Node {
        int data;
        Node left;
        Node right;


        Node(int data) {
            this.data=data;
            left=null;
            right=null;
        }
    }
    public static Node insert(Node node, int value) {

        // Check whether node is null.
        // If it is, create a new node.
        if(node==null){
            node=new Node(value);
            return node;
        }

        // If value is smaller than node.data,
        if(value<node.data){
            // recursively insert into the left subtree.
            node.left=insert(node.left,value);
        }

        // If value is greater than node.data,
        else if(value>node.data){
            // recursively insert into the right subtree.
            node.right=insert(node.right,value);
        }
        //Return node.
        return node;
    }
    public static Node findMin(Node node) {

        // Continue moving to the left child
        // while a left child exists.
        while(node!=null && node.left!=null){
            node=node.left;
        }
        // Return the smallest node.
        return node;
    }
    public static Node delete(Node node, int value) {

        // If node is null, return null.
        if(node==null){
            return null;
        }

        // Search for the value to be deleted
        //  If value is smaller than node.data, recursively delete from the left subtree.
        if(value<node.data){
            node.left=delete(node.left,value);
        }
        //  If value is greater than node.data, recursively delete from the right subtree.
        else if(value>node.data){
            node.right=delete(node.right,value);
        }
        //  Otherwise, the node has been found. value==node.data
        else{
            // CASE 1:
            // Check whether the node has no children(left and right).
            if(node.left==null && node.right==null){
                //Then return null
                return null;
            }
            else if(node.left==null){
                // CASE2: One child
                // If it has no left child,
                // return node.right.
                return node.right;
                }
            // If it has no right child,
            else if(node.right==null){
                    // return node.left.
                return node.left;
            }
            // CASE 3: Two children
            // Find the smallest node in the right subtree while using findmin() method
            // and assign it as the successor
            Node successor=findMin(node.right);
            //  Copy its value into node.data. (node.data=successor.data)
            node.data=successor.data;
            // Delete the original successor node from the right subtree
            // while calling recursive delete(node.right, successor.data) method
            node.right=delete(node.right,successor.data);
        }
        // Return root.
        return node;
    }
    public static void inorder(Node root) {

        // Check whether root is null.
        if(root==null){
            return;
        }
        // Traverse the left subtree.
        inorder(root.left);

        // Print root.data.
        System.out.print(root.data+" ");

        // Traverse the right subtree.
        inorder(root.right);
    }

    public static void preorder(Node root) {

        // Check whether root is null.
        if(root==null){
            return;
        }

        // Print root.data.
        System.out.print(root.data+" ");

        // Traverse the left subtree.
        preorder(root.left);

        // Traverse the right subtree.
        preorder(root.right);
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Node root = null;

        // Read number of elements
        System.out.print("Enter the number of elements: ");
        int n = input.nextInt();
        // Insert elements
        System.out.println("Enter " + n + " elements:");

        for (int i = 0; i < n; i++) {
            int value = input.nextInt();

            // Insert value into the BST.
            root = insert(root, value);
        }

        // Display initial tree with inorder and preorder
        System.out.println("\nInitial BST:");

        System.out.print("Inorder: ");
        inorder(root);

        System.out.print("\nPreorder: ");
        preorder(root);

        // Case 1: Delete a leaf node (20)
        System.out.print("\n\nEnter a leaf node to delete: ");
        int leafValue = input.nextInt();

        // Delete the leaf node.
        root = delete(root,leafValue);

        System.out.println("After deleting the leaf node:");
        System.out.print("Inorder: ");
        inorder(root);

        // Case 2: Delete a node with one child (60)
        System.out.print("\n\n Enter a node with one child to delete: ");
        int oneChildValue = input.nextInt();

        // Delete the node with one child.
        root = delete(root,oneChildValue);

        System.out.println("After deleting the node with one child:");
        System.out.print("Inorder: ");
        inorder(root);

        // Case 3: Delete a node with two children (70)
        System.out.print("\n\nEnter a node with two children to delete: ");
        int twoChildrenValue = input.nextInt();

        //Delete the node with two children.
        root =delete(root, twoChildrenValue);

        System.out.println("After deleting the node with two children:");
        System.out.print("Inorder: ");
        inorder(root);

        // Display final tree
        System.out.println("\n\nFinal BST:");


        System.out.print("Preorder: ");
        preorder(root);

        input.close();

    }
}
