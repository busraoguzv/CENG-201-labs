package Exercise1;
import java.util.Arrays;
import java.util.Scanner;
import java.util.Stack;

public class ChocolateDistrDemo {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter total number of chocolate packets: ");
        int n=input.nextInt();

        int[] arr=new int[n];
        System.out.println("Enter the chocolates in each packet: ");
        for(int i=0;i<n;i++){
            arr[i]=input.nextInt();
        }
        System.out.println("Enter  number of students: ");
        int m=input.nextInt();
        int[] selected=ChocolateDistribution.findMinDifference(arr,m);
        if(selected==null){
            System.out.println("Invalid number of students.");
        }else{
            int minDifference=selected[m-1]-selected[0];
            System.out.println("Selected packets: "+Arrays.toString(selected));
            System.out.println("Minimum difference: "+minDifference);
        }
        input.close();
    }
}
