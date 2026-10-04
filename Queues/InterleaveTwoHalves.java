import java.util.*;

public class InterleaveTwoHalves {
    public static void halve(Queue<Integer> q) {
        Queue<Integer> firstHalf = new LinkedList<>();
        int size = q.size();

        for (int i = 0; i < size / 2; i++) {
            firstHalf.add(q.remove());
        }
        while (!firstHalf.isEmpty()) {
            q.add(firstHalf.remove());
            q.add(q.remove());
        }

    }

    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        for (int i = 1; i <= 10; i++) {
            q.add(i);
        }
        halve(q);
        while (!q.isEmpty()) {
            System.out.println(q.remove());
        }


        // QUEUE REVERSAL 
        Queue<Integer> q1 = new LinkedList<>();
        for (int i = 1; i <= 5; i++) {
            q1.add(i);
        }
        Stack<Integer> s = new Stack<>();
        while(!q1.isEmpty()){
            s.push(q1.remove());
        }
        while(!s.isEmpty()){
            q1.add(s.pop());
        }
       
        while (!q1.isEmpty()) {
            System.out.println(q1.remove());
        }

    }
}
