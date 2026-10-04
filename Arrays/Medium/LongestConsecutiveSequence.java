import java.util.*;
public class LongestConsecutiveSequence {
    public static int longestConsecutive(int[] nums){
        HashSet<Integer> set = new HashSet<>();
        for(int i : nums){
            set.add(i);
        }
        int longest = 0;
        for(int ele : nums){
            if(!set.contains(ele-1)){
                int count = 1;
                int current = ele;

                while(set.contains(current+1)){
                    count++;
                    current++;
                }

                longest = Math.max(count, longest);
            }
        }
        return longest;
    }

    public static void main(String[] args) {
        int nums[] = {0, 3, 7, 2, 5, 8, 4, 6, 0, 1};
        int answer =  longestConsecutive(nums); 
        System.out.println(answer);
    }
}
