import java.util.*;

public class CircularArrayLoop2 {

    /*
     * LeetCode 457 - Circular Array Loop
     *
     * Given a circular integer array nums, determine
     * whether there exists a cycle.
     *
     * Rules:
     * 1. The cycle must contain more than one element.
     * 2. All elements must move in the same direction.
     * 3. The movement must eventually return to an
     * already visited index.
     *
     * Positive value = Forward movement
     * Negative value = Backward movement
     *
     * Example 1:
     * Input: [2, -1, 1, 2, 2]
     * Output: true
     *
     * Example 2:
     * Input: [-1, 2]
     * Output: false
     *
     * Example 3:
     * Input: [-2, 1, -1, -2, -2]
     * Output: false
     *
     * Constraints:
     * 1 <= nums.length <= 5000
     * -1000 <= nums[i] <= 1000
     * nums[i] != 0
     */

    public static int nextIndex(int[] nums, int i) {

        int next = i; // current index
        int seq = nums[i]; // how many positions should i move
        if (seq > 0) { // if positive , move forwards
            next = (next + seq) % nums.length;
        } else { // negative , move backwards
            int mod = seq % nums.length;
            int forward = nums.length + mod;
            next = (i + forward) % nums.length;
        }

        return next;
    }

    public static boolean circularArrayLoop(int[] nums) {

        int n = nums.length;

        for (int i = 0; i < n; i++) { // check the cycle starting from every ith index

            if (nums[i] == 0) {
                continue;
            }

            Set<Integer> set = new HashSet<>();
            set.add(i); // add the current index to set
            boolean isPositive = nums[i] > 0; // check if the current number is positive or negative , thats our cycle
                                              // positive or negative
            int currentIndex = i;

            while (true) {
                int next = nextIndex(nums, currentIndex); // calculate the next index , after moving the nums[i] steps

                if (isPositive) { // if cycle is positive
                    if (nums[next] < 0) { // next element is negative , break the loop
                        break;
                    } else {
                        if (set.contains(next)) { // if next index is present in set , a cycle is formed
                            if (currentIndex != next) { // we should check current index != next index as the cycle
                                                        // length should be greater than 1
                                return true; // if not equal , then cycle exits with length > 1
                            } else {
                                break; // cycle length is 1 , break the loop
                            }

                        }
                        set.add(next); // add the next index in set
                    }

                } else {
                    if (nums[next] > 0) {
                        break;
                    } else {
                        if (set.contains(next)) {
                            if (currentIndex != next) {
                                return true;
                            } else {
                                break;
                            }
                        }
                        set.add(next);
                    }

                }
                currentIndex = next; // move to the next index
            }

            //path marking , after exploring a path from a index , we mark all the elements (of same type) of that path  as zero
            // so that we dont need to process them anymore , we continue when nums[i] is 0 . 
            // It helps avoid repeating work on paths already proven unable to produce a valid cycle. 

            currentIndex = i;

            if (isPositive) {
                while (nums[currentIndex] > 0) {
                    int next = nextIndex(nums, currentIndex);
                    nums[currentIndex] = 0;
                    currentIndex = next;
                }

            } else {
                while (nums[currentIndex] < 0) {
                    int next = nextIndex(nums, currentIndex);
                    nums[currentIndex] = 0;
                    currentIndex = next;
                }

            }

        }

        return false;
    }

    // T.C - O(n^2) , S.C - O(n)

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Sample input
        int[] nums = { 1,1,1,1,1 };

        boolean result = circularArrayLoop(nums);

        System.out.println("Output: " + result);

        sc.close();
    }
}
