package Exercise1;

public class Stack {

    private Node top;

    public Stack() {
        top = null;
    }

    // STEP 1:
    // Implement push().
    public void push(String value){
        // 1. Create a new Node using the given value.
        Node newNode=new Node(value);
        // 2. Set the new node's next reference to the current top.
        newNode.next=top;
        // 3. Update top to point to the new node.
        top=newNode;
    }
    // STEP 2:
    // Implement pop().
    public String pop() {
        // 1. Check whether the stack is empty.
        if(isEmpty()){
            // 2. If it is empty, return null.
            return null;
        }
        // 3. Store the data of the top node.
        String removed=top.data;
        // 4. Move top to the next node.
        top=top.next;
        // 5. Return the stored data.
        return removed;

    }

    // STEP 3:
    // Implement peek().
    public String peek() {
        // 1. Check whether the stack is empty.
        if (isEmpty()) {
            // 2. If it is empty, return null.
            return null;
        }
        // 3. Otherwise, return the data of the top node.
        return top.data;
        // Do not remove the node.
    }

    // STEP 4:


    public boolean isEmpty() {
        // Return true if top is null.
        // Otherwise, return false.
        if(top==null){
            return true;
        }
        return false;
    }

    public void display() {

        if (isEmpty()) {
            System.out.println("Empty");
            return;
        }

        Node current = top;

        while (current != null) {

            System.out.print(current.data);

            if (current.next != null) {
                System.out.print(" -> ");
            }

            current = current.next;
        }

        System.out.println();
    }
}