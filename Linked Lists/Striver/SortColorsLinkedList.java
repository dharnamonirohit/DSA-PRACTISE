public class SortColorsLinkedList {

    // Standard LeetCode ListNode definition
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

    // Your sorting logic method
    public static ListNode sortColors(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        ListNode zeroHead = new ListNode(-1);
        ListNode oneHead = new ListNode(-1);
        ListNode twoHead = new ListNode(-1);

        ListNode zero = zeroHead;
        ListNode one = oneHead;
        ListNode two = twoHead;

        ListNode temp = head;

        // Separate nodes into 0s, 1s, and 2s lists
        while (temp != null) {
            if (temp.val == 0) {
                zero.next = temp;
                zero = zero.next;
            } else if (temp.val == 1) {
                one.next = temp;
                one = one.next;
            } else if (temp.val == 2) {
                two.next = temp;
                two = two.next;
            }
            temp = temp.next;
        }

        // Connect the three lists together safely
        zero.next = (oneHead.next != null) ? oneHead.next : twoHead.next;

        one.next = twoHead.next;

        two.next = null; // Terminate the end of the 2s list

        return zeroHead.next;
    }

    // Helper method to print the linked list
    private static void print(ListNode head) {
        ListNode temp = head;
        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    // Helper method to convert an array to a linked list
    private static ListNode convertArrtoLL(int[] arr) {
        if (arr == null || arr.length == 0)
            return null;
        ListNode head = new ListNode(arr[0]);
        ListNode mover = head;
        for (int i = 1; i < arr.length; i++) {
            mover.next = new ListNode(arr[i]);
            mover = mover.next;
        }
        return head;
    }

    public static void main(String[] args) {
        // Test array with mixed 0s, 1s, and 2s
        int[] arr = { 1, 0, 2, 1, 0, 2, 1 };
        ListNode head = convertArrtoLL(arr);

        System.out.print("Original List: ");
        print(head);

        // Sort the linked list
        head = sortColors(head);

        System.out.print("Sorted List:   ");
        print(head);
    }
}