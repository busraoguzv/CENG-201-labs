package Exercise3;
/**
 * Stack.java
 * Your Name:        Hanife Büşra Oğuz
 * Your Student ID:  240444012
 * Your Date:        16.11.2026
 */


public class Stack {

    private char[] items;
    private int top;

    public Stack(int capacity) {
        items = new char[capacity];

        // Initialize top to indicate an empty stack.
        top = -1;
    }

    public void push(char value) {

        // Step 1: Check whether the stack is full.
        if(top==items.length-1) {
            System.out.println("Stack is full");
        }
        // Step 2: Increase top.
        // Step 3: Insert the character at the top position.
        items[++top] = value;

    }

    public char pop() {

        // Step 1: Check whether the stack is empty.
        if(isEmpty()) {
            System.out.println("Stack is empty");
        }

        // Step 2: Store the character at the top position.
        char popped=items[top];

        // Step 3: Decrease top.
        top--;

        // Step 4: Return the removed character.
        return popped;
    }

    public char peek() {

        // Check whether the stack is empty.
        if(isEmpty()) {
            System.out.println("Stack is empty");
        }

        // Return the character at the top without removing it.
        return items[top];
    }

    public boolean isEmpty() {

        // Return true if the stack is empty.
        if(top==-1){
            return true;
        }
        return false;
    }

    public boolean isFull() {

        // Return true if the stack is full.
        if(top==items.length-1){
            return true;
        }
        return false;
    }
}
