import java.util.*;
public class SumOfThreeNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] nums = { 2 , 1 , 5 , 9 , 3 , 2 };

        // find the maximum sum of three numbers in a subarray  (fixed sized window problem) 

        int sum = 0;
        int max = 0;
        int k = 3;
        int j = 0;

        for(j = 0 ; j < k ; j++){
            sum += nums[j];
        }

        max = Math.max(max,sum);

        int i = 0;

        while(j < nums.length){
            sum += nums[j];
            sum -= nums[i];

            i++;
            j++;

            max = Math.max(sum,max);
        }

        System.out.println(max);


    }
}
