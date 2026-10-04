import java.util.*;
public class LongestSubarrayWithSumZero {
    public static void main(String[] args) {
        int[] arr = {15,-2,2,-8,1,7,10,23};

        HashMap<Integer,Integer> map = new HashMap<>();

        map.put(0, -1);

        int sum = 0 , len = 0;

        for(int j = 0 ; j < arr.length ; j++){
            sum += arr[j];
 
            // if (sum == 0)                             // arr = [1, -1, 3] , The HashMap stores previously seen prefix sums.
            //     len = j + 1;

            if(map.containsKey(sum)){
                len = Math.max(len, j - map.get(sum));
            }else{
                map.put(sum, j);
            }
        }

        System.out.println("Longest SubArray with sum zero is " + len);

    }
}
