public class SmallestSubArraySum {
    public static void main(String[] args) {
        int[] nums = {2,3,1,2,4,3};

        //find the smallest subarray size with sum greater than or equal to target

        int target = 7;

        int min = Integer.MAX_VALUE;
        int sum = 0;
        int j = 0;
        int i = 0;

        while(j < nums.length){
            sum += nums[j];

            while(sum >= target){
                min = Math.min(min,j-i+1);
                sum -= nums[i];
                i++;
            }

            j++;
        }

        System.out.println(min);


    }
}
