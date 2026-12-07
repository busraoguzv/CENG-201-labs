package Exercise2;

public class StudentQueue {

    class Node {
        Student data;
        Node next;

        Node(Student data) {
            this.data = data;
        }
    }

    Node front;
    Node rear;

    // Check whether the queue is empty.
    public boolean isEmpty() {
        return front==null && rear==null;
    }

    // Add a student to the rear of the queue.
    public void enqueue(Student s) {
        // Create a new node.
        Node newNode=new Node(s);
        // If the queue is empty, update front and rear.
        if(isEmpty()){
            front=rear=newNode;
            return;
        }
        // Otherwise, connect the current rear to the new node.
        rear.next=newNode;
        // Update rear.
        rear=newNode;

    }

    // Remove and return the student at the front.
    public Student dequeue() {
        //Check whether the queue is empty.
        if(isEmpty()){
            return null;
        }
        //Store the data of the front node.
        Student removed=front.data;
        //Move front to the next node.
        front=front.next;
        // If front becomes null, update rear to null.
        if(front==null){
            rear=null;
        }
        // Return the removed student.
        return removed;
    }

    public void display() {
        Node current = front;

        System.out.println("\nWaiting Queue:");

        if (isEmpty()) {
            System.out.println("No students are waiting.");
            return;
        }

        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}