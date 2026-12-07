package Exercise1;

public class Queue {
    private Node front;
    private Node rear;

    public Queue() {
        front = null;
        rear = null;
    }

    // Implement enqueue().
    // Add a new node at the rear of the queue.
    public void enqueue(int value) {
        Node newNode=new Node(value);
        if(isEmpty()){
            front=rear=newNode;
            return;
        }
        rear.next=newNode;
        rear=newNode;
    }

    // Implement dequeue().
    // Remove and return the front element.
    public int dequeue() {
        if(isEmpty()){
            System.out.println("Queue is empty.");
            return -1;
        }
        int removed= front.data;
        front=front.next;
        if(front==null){
            rear=null;
        }
        return removed;
    }

    //Implement isEmpty().
    public boolean isEmpty() {
        return front==null && rear==null;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Empty");
            return;
        }

        Node current = front;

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