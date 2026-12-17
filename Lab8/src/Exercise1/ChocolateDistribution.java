package Exercise1;
public class ChocolateDistribution {

    //Implement Merge Sort.
    public static void mergeSort(int[] arr, int left, int right) {

        //Check whether the subarray has more than one element.
        if(left<right){
            //Find the middle index.
            int mid=(left+right)/2;//index of midpoint
            //Recursively sort the left half.
            mergeSort(arr,left,mid);
            //Recursively sort the right half.
            mergeSort(arr,mid+1,right);
            //Merge the two sorted halves.
            merge(arr,left,mid,right);
        }
    }

    //Merge two sorted subarrays.
    public static void merge(int[] arr, int left, int mid, int right) {

        //Create temporary arrays for the left and right halves.
        int[] tempArrayLeft=new int[mid-left+1];
        int[] tempArrayRight=new int[right-mid];

        //Copy the elements into the temporary arrays.
        for(int i=0;i<tempArrayLeft.length;i++){
            tempArrayLeft[i]=arr[left+i];
        }
        for(int j=0;j<tempArrayRight.length;j++){
            tempArrayRight[j]=arr[mid+j+1];
        }
        // Step 3: Initialize index variables for both arrays
        // and the original array.
        int i=0;
        int j=0;
        int k=left;
        // Compare elements and copy the smaller one
        // into the original array.
        while(i<tempArrayLeft.length&&j<tempArrayRight.length){
            if(tempArrayLeft[i]<=tempArrayRight[j]){
                arr[k++]=tempArrayLeft[i++];
            }else{
                arr[k++]=tempArrayRight[j++];
            }
        }
        // Step 5: Copy any remaining elements.
        while(i<tempArrayLeft.length){
            arr[k++]=tempArrayLeft[i++];
        }
        while(j<tempArrayRight.length){
            arr[k++]=tempArrayRight[j++];
        }
    }

    //Find the minimum difference.
    public static int[] findMinDifference(int[] arr, int m) {

        int n = arr.length;

        // Step 1: Check whether the number of students is valid.
        if(n<m||m<=0) {
            // If m <= 0 or m > n, return null.
            return null;
        }
        //Sort the array using the mergeSort() method.
        mergeSort(arr, 0, n-1);


        // Step 3: Initialize the minimum difference.
        // Use Integer.MAX_VALUE.
        int minDiff=Integer.MAX_VALUE;

        // Step 4: Create a variable to store the starting index
        // of the group that has the minimum difference.
        // Initialize it to 0.
        int startIndex=0;

        // Step 5: Examine every consecutive group of m packets.
        // Use a for loop from i = 0 to i <= n - m.
        for(int i=0;i<=n-m;i++){
            //Calculate the difference between the
            //last and first elements of the current group.
            int currentDiff=arr[i+m-1]-arr[i];

            // Step 7: If the calculated difference is smaller
            if(currentDiff<minDiff){
                // than the current minimum difference:
                // - Update minDifference.
                minDiff=currentDiff;
                // - Update the starting index of the selected group.
                startIndex=i;

            }
        }

        // Step 8: Create a new integer array of size m
        // to store the selected packets.
        int[] selected=new int[m];

        // Step 9: Copy the selected m packets from the sorted
        // array into the new array.
        for(int i=0;i<m;i++){
            selected[i]=arr[startIndex+i];
        }
        // Step 10: Return the array containing the selected packets.
        return selected;
    }
}