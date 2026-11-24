package Exercise3;

/**
 * PalindromeDemo.java
 * Your Name:        Hanife Büşra Oğuz
 * Your Student ID:  240444012
 * Your Date:        16.11.2026
 */

import java.util.Scanner;

public class PalindromeDemo {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Step 1: Ask the user to enter a string.
        System.out.print("Enter a string: ");
        String text = input.nextLine();

        // Step 2: Create a Stack and a Queue.
        // Use the length of the input string as capacity.
        int length=text.length();
        Stack stack =new Stack(length);
        Queue queue=new Queue(length);

        // Step 3: Traverse the string from left to right.
        for(int i=0;i<length;i++){
            // Get the character at the current index.
            char ch=text.charAt(i);
            // Insert the character into the stack.
            stack.push(ch);
            // Insert the same character into the queue.
            queue.enqueue(ch);
        }
        // Step 4: Assume the string is a palindrome.
        boolean isPalindrome = true;

        // Step 5: Compare characters while the queue is not empty.
        while(!queue.isEmpty()){
            // Remove one character from the stack.
            char stackCh=stack.pop();
            // Remove one character from the queue.
            char queueCh=queue.dequeue();
            // Compare the two characters.
            if(stackCh!=queueCh){
                // If they are different, update isPalindrome.
                isPalindrome=false;
                // Stop comparing if a mismatch is found.
                break;
            }

        }
        // Step 6: Display whether the string is a palindrome.
        if(isPalindrome){
            System.out.println("\""+text+"\""+" is a palindrome.");
        }else{
            System.out.println("\""+ text+"\""+" is not a palindrome.");
        }



        input.close();
    }
}