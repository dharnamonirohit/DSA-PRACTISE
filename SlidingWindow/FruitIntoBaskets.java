import java.util.*;
class FruitIntoBaskets{
    public static int totalFruit(int[] fruits) {

        HashMap<Integer, Integer> map = new HashMap<>();   // stores frequency of elements 
 
        int left = 0;
        int maxLen = 0;

        for (int right = 0; right < fruits.length; right++) {

            map.put(fruits[right],
                map.getOrDefault(fruits[right], 0) + 1);            //update element frequency

            while (map.size() > 2) {                //till an element is removed from map , reduce the frequency and update left pointer , the element with least frequency will be removed 

                map.put(fruits[left],
                    map.get(fruits[left]) - 1);

                if (map.get(fruits[left]) == 0) {
                    map.remove(fruits[left]);
                }

                left++;
            }

            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }
    public static void main(String[] args) {
        int[] fruits = {1,2,3,2,2};
        System.out.println(totalFruit(fruits));
    }
}
