import java.util.*;
public class SortByFrequency {
    public static void main(String[] args) {
        String s = "tree";   // arrange the charcaters in according to decreasing order of their frequency 
        // count of charcaters (char,count) , arrange the characters based on count 
        HashMap<Character, Integer> map = new HashMap<>();

        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        PriorityQueue<Character> pq = new PriorityQueue<>((a,b) -> map.get(b) - map.get(a));

        pq.addAll(map.keySet());

        StringBuilder sb = new StringBuilder();

        while(!pq.isEmpty()){
            char ch = pq.poll();

            for(int i = 0 ; i < map.get(ch) ; i++){
                sb.append(ch);
            }
        }
        System.out.println(sb);
    }
}
