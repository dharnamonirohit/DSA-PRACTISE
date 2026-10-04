public class OddEvenLinkedList {

    // Definition for singly-linked list node
    static class ListNode {
        int val;
        ListNode next;

        ListNode() {
        }

        ListNode(int val) {
            this.val = val;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

    // Method to implement
    public ListNode oddEvenList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        ListNode odd = head;
        ListNode even = head.next;
        ListNode evenHead = head.next;

        while(even != null && even.next != null){
            odd.next = even.next;
            odd = odd.next;

            even.next = odd.next;
            even = even.next;
        }
        odd.next = evenHead;
        return head;
    }

    // Utility method to build a LinkedList from an array
    public static ListNode buildList(int[] arr) {
        if (arr.length == 0)
            return null;
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        for (int val : arr) {
            curr.next = new ListNode(val);
            curr = curr.next;
        }
        return dummy.next;
    }

    // Utility method to print a LinkedList
    public static void printList(ListNode head) {
        ListNode curr = head;
        while (curr != null) {
            System.out.print(curr.val + (curr.next != null ? " -> " : ""));
            curr = curr.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        OddEvenLinkedList sol = new OddEvenLinkedList();

        // Example Input: [1, 2, 3, 4, 5] -> Expected Output: [1, 3, 5, 2, 4]
        ListNode head = buildList(new int[] { 1, 2, 3, 4, 5 });

        System.out.print("Original List: ");
        printList(head);

        ListNode result = sol.oddEvenList(head);

        System.out.print("Odd Even List: ");
        printList(result);
    }
}