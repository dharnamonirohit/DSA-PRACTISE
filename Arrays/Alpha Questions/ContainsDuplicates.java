import java.util.*;

public class ContainsDuplicates {
    public static boolean allDistinct(int[] nums) {
        Arrays.sort(nums);

        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] == nums[i + 1]) {
                return false; // duplicate found
            }
        }
        return true;
    }
    public static void main(String[] args) {
        int[] nums = {1,2,3,1};
        System.out.println(allDistinct(nums));
    }
}
    

