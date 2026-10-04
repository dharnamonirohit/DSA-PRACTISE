import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MajorityElement {
    public static void main(String[] args) {
        int[] nums = { 1, 2, 3, 1, 2, 1, 1 }; // element which appears more than n/3 times.
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {                      //store frequency of each element.
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
 
        List<Integer> ans = new ArrayList<>();
        int threshold = nums.length / 3;

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {    // iterate through values(frequency) of hashmap and find max(n/3) value.
            if (entry.getValue() > threshold) {
                ans.add(entry.getKey());
            }
        }

        System.out.println(ans);
    }
}