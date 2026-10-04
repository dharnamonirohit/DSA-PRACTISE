import java.util.*;
public class maximumSubArraySum {
    public static void main(String[] args) {
        int arr[] = {2,4,6,8,10};
        int  max = Integer.MIN_VALUE , min = Integer.MAX_VALUE;
        int n = arr.length;


        //BRUTE FORCE APPROACH - O(n^3)
        // for(int i = 0 ; i < n ; i++){
        //     int start = i;

        //     for(int j = i ; j < n ; j++){
        //         int end = j;
        //         int sum = 0;

        //         for(int k = start ; k <= end ; k++){
        //             System.out.print(arr[k] + " ");
        //             sum += arr[k];
        //             if (sum > max) {
        //                 max = sum;
        //             }
        //             if (sum < min) {
        //                 min = sum;
        //             }
        //         }
        //         System.out.println();
               
        //     }
        // }
        // System.out.print(min +  " " +  max);



        // Prefix Array Approach - O(n^2)
        // int prefix[] = new int[n];
        // int currSum = 0 , maxSum = 0;
        // prefix[0] = arr[0];
        // for(int i = 1 ; i < n ; i++){
        //     prefix[i] = prefix[i-1] + arr[i];            //each element stores the sum of the previous elements 
        // }
        // for(int i = 0 ; i < n ; i++){
        //     int start = i;
        //     for(int j = i ; j < n ; j++){
        //         int end = j;
        //         currSum = start == 0 ? prefix[end] : prefix[end] - prefix[start-1];
        //         if(maxSum < currSum){
        //             maxSum = currSum;
        //         }
        //     }
        // }
        // System.out.println(maxSum);



        //Optimized Approach KADANE'S ALGORITHM - O(n)
        int currSum = 0 , maxSum = Integer.MIN_VALUE;
        for(int i = 0 ; i < n ; i++){
            currSum += arr[i];
            maxSum = currSum > maxSum ? currSum : maxSum;
            if(currSum < 0){
                currSum = 0;
            }
        }
        System.out.println(maxSum);   
    }
}
