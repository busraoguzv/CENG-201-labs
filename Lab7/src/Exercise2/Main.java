package Exercise2;


public class Main {
    public static void main(String[] args) {
        StudentQueue waitingQueue = new StudentQueue();
        StudentDoublyList studentList = new StudentDoublyList();
        //Create five Student objects.
        Student s1 = new Student(24444001, "Ali", 0);
        Student s2 = new Student(24444002, "Ayse", 0);
        Student s3 = new Student(24444003, "Mehmet", 0);
        Student s4 = new Student(24444004, "Zeynep", 0);
        Student s5 = new Student(24444005, "Can", 0);
        //Insert all students into studentList.
        studentList.insertEnd(s1);
        studentList.insertEnd(s2);
        studentList.insertEnd(s3);
        studentList.insertEnd(s4);
        studentList.insertEnd(s5);
        //Enqueue all students into waitingQueue.
        waitingQueue.enqueue(s1);
        waitingQueue.enqueue(s2);
        waitingQueue.enqueue(s3);
        waitingQueue.enqueue(s4);
        waitingQueue.enqueue(s5);
        //Display the initial waiting queue.
        waitingQueue.display();
        //Grade the first three students.
        System.out.println("\n--- Grading Assignments ---");
        int[] ids = {24444001, 24444002, 24444003};
        int[] grades = {80, 95, 65};
        for (int i = 0; i < 3; i++) {
            Student gradedStudent = waitingQueue.dequeue();
            if (gradedStudent != null) {
                studentList.updateGrade(ids[i], grades[i]);
                System.out.println(gradedStudent.name + " graded: " + grades[i]);
            }
        }
        //Display the remaining waiting queue.
        waitingQueue.display();
        //Search for student ID 24444004.
        System.out.println("\n--- Search Student ---");
        Student found = studentList.search(24444004);
        if (found != null) {
            System.out.println("Student found: " + found);
        } else {
            System.out.println("Student not found.");
        }
        //Delete student ID 24444005.
        System.out.println("\n--- Delete Student ---");
        boolean deleted = studentList.delete(24444005);
        if (deleted) {
            System.out.println("Student 24444005 deleted successfully.");
        } else {
            System.out.println("Student 24444005 not found.");
        }
        //Display all student records.
        studentList.displayForward();
        //Choose one of the sorting algorithms and display the record.
        System.out.println("\n--- Selection Sort Result ---");
        studentList.selectionSort();
        studentList.displayForward();
        System.out.println("\n--- Insertion Sort Result ---");
        studentList.insertionSort();
        studentList.displayForward();
    }
}