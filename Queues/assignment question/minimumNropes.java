import java.util.*;
public class minimumNropes {
    static int minCost(int arr[]){
        int result = 0;
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int num : arr){
            pq.add(num);
        }
        while(pq.size() > 1){
            int first = pq.poll();
            int second = pq.poll();
            result += first + second;
            pq.add(first+second);
        }
        return result;
    }
    public static void main(String[] args) {
        int[] ropes = { 4, 3, 2, 6 };
        System.out.println(minCost(ropes));
    }
}
