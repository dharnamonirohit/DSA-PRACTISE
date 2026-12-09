public class SortTwoColors {
    public static void sortcolors(int[] nums){
        int left = 0;
        int right = nums.length - 1;
        while(left < right){
            if(nums[left] == 0){
                left++;
            }else{
                int temp = nums[left];
                nums[left] = nums[right];
                nums[right] = temp;
                right--;
            }
        }
    }
    public static void main(String[] args) {
        int[] nums = {0,1,1,1,0,0,1,1};
        for (int i : nums) {
            System.out.print(i + " ");
        }
        System.out.println();
        sortcolors(nums);
        for(int i : nums){
            System.out.print(i + " ");
        }



    }
}
