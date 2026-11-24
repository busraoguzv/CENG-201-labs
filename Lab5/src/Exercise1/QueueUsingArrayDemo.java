package Exercise1;

/**
 * Your Name:        Hanife Büşra Oğuz
 * Your Student ID:  240444012
 * Your Date:        16.11.2026
 */

public class QueueUsingArrayDemo {

    public static void main(String[] args) {

        String[] students = {
                "Ali", "Ayse", "Mehmet", "Zeynep", "Ahmet",
                "Elif", "Mustafa", "Fatma", "Can", "Ece",
                "Burak", "Deniz", "Emre", "Selin", "Mert",
                "Ceren", "Kerem", "Dilan", "Onur", "Seda"
        };

        //Creating a Queue object with capacity 10.
        Queue<String> queue=new Queue<>(10);


        //Inserting the first 10 student names into the queue.
        // with for loop.
        for(int i=0;i<10;i++){
            queue.enqueue(students[i]);
        }

        //Display the original queue.
        System.out.print("Original Queue: "+queue.toString());


        //Display the queue size.
        System.out.println("\nQueue Size:"+queue.size());


        //Display the first student using peek().
        System.out.println("First Student:"+queue.peek());


        //Remove three students using dequeue().
        System.out.println("\nRemoving three students:");
        // Display the name of each removed student.
        for(int i=0;i<3;i++){
            System.out.println("Removed:"+queue.dequeue());
        }

        //Display the remaining queue.
        System.out.println("\nQueue After Removal:"+queue.toString());




        //Display the final queue size.
        System.out.println("Final Queue Size:"+queue.size());

        //QUESTION: if I want to add the student[11], (because I have dequeue 3 student so there is empty parts in the array)
        // Try the code bellow and give an answer to: why does it give an error? and what can you use to add the 11 student to the array?
        //we removed elements in array so there are empty spaces
        // but if we do rear++ it not show empty spaces so we should make rear=(rear+1)%capacity
        // so we can add elements in empty spaces
        queue.enqueue(students[11]);
        System.out.println("Queue Size: " + queue.size());
    }
}