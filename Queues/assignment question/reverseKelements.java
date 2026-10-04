import java.util.LinkedList;
import java.util.Queue;
import java.util.*;

public class reverseKelements {

    static void reverseFirstK(Queue<Integer> q, int k) {
        if (q.isEmpty() || k > q.size())
            return;
        if (k <= 0)
            return;

        Stack<Integer> s = new Stack<>();

        /*
         * Push the first K elements
         * into a Stack
         */
        for (int i = 0; i < k; i++) {
            s.push(q.poll());
        }

        /*
         * Enqueue the contents of stack
         * at the back of the queue
         */
        while (!s.isEmpty()) {
            q.add(s.pop());
        }

        /*
         * Remove the remaining elements and
         * enqueue them at the end of the Queue
         */
        for (int i = 0; i < q.size() - k; i++) {
            q.add(q.poll());
        }
    }

    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<Integer>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);

        int k = 3;

        reverseFirstK(q, k);

        while (!q.isEmpty()) {
            System.out.print(q.peek() + " ");
            q.poll();
        }
    }
}
