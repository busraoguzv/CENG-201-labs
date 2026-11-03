package Exercise1;

/**
 * BracketStack.java
 *
 * Your Name:        Hanife Büşra Oğuz
 * Your Student ID:  240444012
 * Your Date:        26.11.2026
 */

public class BracketStack {

    private class Node {
        char data;
        Node next;

        Node(char data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node top;

    public BracketStack() {
        top = null;
    }

    //Add an element to the top of the stack
    public void push(char value) {
        Node newNode=new Node(value);
        // connect newNode to the current top
        newNode.next=top;
        // update top
        top=newNode;

    }

    // Remove and return the top element
    public char pop() {
        if(isEmpty()){
            return '\0';
        }
        char poppedChar=top.data;// After saving top.data
        top=top.next;//the new top should be the node that comes after the current top.
        return poppedChar;

    }

    //Return the top element without removing it
    public char peek() {
        // Control if the stack is empty; if it is
        if(isEmpty()){
            return '\0';//then return null
        }
        // if not return the data of the top
        return top.data;
    }

    //Check whether the stack is empty
    public boolean isEmpty() {
        return top==null;
    }
}