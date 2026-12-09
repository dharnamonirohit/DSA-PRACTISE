
import java.util.*;

class Node {
    int data;
    Node next;

    Node(int d) {
        data = d;
        next = null;
    }
}

class Solution {
    public ArrayList<Node> splitList(Node head) {

        ArrayList<Node> list = new ArrayList<>();

        Node slow = head;
        Node fast = head.next;

        while(fast != head && fast.next != head){    // goes till last second node , the fast should stop at the last node.
            slow = slow.next;
            fast = fast.next;

            if(fast.next != head){                 // if fast is on last second node , we only update fast by one thus pointing to last node
                fast = fast.next;
            }
        }

        fast.next = slow.next;                  // point the last node to head of second ll
        slow.next = head;                       // point the last node of first ll to head

        list.add(head);
        list.add(fast.next);

        return list;
    }
}

public class SplitCircularLL {
    public static void main(String[] args) {

        // Creating circular linked list
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);

        // Making it circular
        head.next.next.next.next.next = head;

        Solution obj = new Solution();

        ArrayList<Node> result = obj.splitList(head);

        // Print first circular linked list
        System.out.print("First half: ");
        printList(result.get(0));

        // Print second circular linked list
        System.out.print("Second half: ");
        printList(result.get(1));
    }

    static void printList(Node head) {
        if (head == null)
            return;

        Node temp = head;

        do {
            System.out.print(temp.data + " ");
            temp = temp.next;
        } while (temp != head);

        

        System.out.println("-> head");
    }
}
