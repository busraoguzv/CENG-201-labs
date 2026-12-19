package Exercise2;

public class StudentDoublyList {

    class Node {
        Student data;
        Node next;
        Node prev;

        Node(Student data) {
            this.data = data;
        }
    }

    Node head;
    Node tail;

    // Insert a student at the end.
    public void insertEnd(Student student) {
        // Create a new node.
        Node newNode=new Node(student);
        //If the list is empty, update head and tail.
        if(head==null){
            head=newNode;
            tail=newNode;
            return;
        }
        //Otherwise, connect the new node to the current tail.
        tail.next=newNode;
        newNode.prev=tail;
        //Update tail.
        tail=newNode;

    }

    //Search for a student using studentId.
    public Student search(int studentId) {
        //Start from head.
        Node temp=head;
        // Traverse the list.
        while(temp!=null){
            //Compare each student's ID with the given ID.
            if(temp.data.studentId==studentId){
                return temp.data;
            }
            temp=temp.next;
        }
        //Return the student if found; otherwise return null.
        return null ;
    }

    // Update a student's grade.
    public boolean updateGrade(int studentId, int newGrade) {
        // Search for the student while calling the search method.
        Student student=search(studentId);
        if(student!=null){
            student.grade=newGrade;
            // If found, update the grade and return true.
            return true;
        }
        // Step 3: Otherwise, return false.
        return false;
    }

    //Delete a student using studentId.
    public boolean delete(int studentId) {
        //Search for the node.
        Node curr=head;
        while (curr != null && curr.data.studentId != studentId) {
            curr=curr.next;
        }
        //Return true if deleted, false otherwise.
        if(curr==null){
            return false;
        }
        //If the node is the head, update head.
        if(curr==head){
            head=curr.next;
            if(head!=null){
                head.prev=null;
            }
        }else{
            //Otherwise, connect its previous node to its next node.
            curr.prev.next=curr.next;
        }
        //If the node is the tail, update tail.
        if(curr==tail){
            tail=curr.prev;
            if(tail!=null){
                tail.next=null;
            }
        }else{
            //Otherwise, update the next node's prev reference.
            curr.next.prev=curr.prev;
        }
        return true;
    }

    //Display records from head to tail.
    public void displayForward() {
        Node current = head;

        System.out.println("\nStudent Records (Forward):");

        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    //Implement Selection Sort (iterative).
    public void selectionSort() {
        // Step 1: Start from the head.
        for(Node i=head;i.next!=null;i=i.next){
            //Assume the current node contains the minimum grade.
            Node minNode=i;
            //Traverse the remaining nodes to find the minimum grade.
            for(Node j=i.next;j!=null;j=j.next){
                if(j.data.grade<minNode.data.grade){
                    minNode=j;
                }
            }
            if(minNode!=i){
                //Swap the Student references in the two nodes.
                Student temp=i.data;
                i.data=minNode.data;
                minNode.data=temp;
            }
            //Move to the next node and repeat.
        }
    }

    //Implement Insertion Sort (iterative).
    public void insertionSort() {
        if (head == null || head.next == null) {
                return;
        }
        //Start from the second node.
        Node current = head.next;
        while (current != null) {
            //Store the current student's information.
            Student key = current.data;
            Node prevNode = current.prev;
            //Compare the current grade with previous grades.
            while (prevNode != null && prevNode.data.grade > key.grade) {
                //Swap the datas of each students
                prevNode.next.data = prevNode.data;
                prevNode = prevNode.prev;
            }
            if (prevNode == null) {
                head.data = key;
            } else {
                prevNode.next.data = key;
            }
            current = current.next;
        }
        //Continue until the end of the list.
    }
}


