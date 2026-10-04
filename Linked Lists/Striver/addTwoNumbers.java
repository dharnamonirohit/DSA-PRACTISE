public class addTwoNumbers {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node addNumbers(Node l1, Node l2) {
        Node dummy = new Node(-1);
        Node t1 = l1;
        Node t2 = l2;
        Node curr = dummy;
        int carry = 0;
        while (t1 != null || t2 != null) {

            int sum = carry;
            
            if (t1 != null)
                sum += t1.data;
            if (t2 != null)
                sum += t2.data;
            Node newNode = new Node(sum % 10);
            carry = sum / 10;

            curr.next = newNode;
            curr = newNode;

            if (t1 != null)
                t1 = t1.next;
            if (t2 != null)
                t2 = t2.next;
        }

        if (carry != 0) {
            Node newNode = new Node(carry);
            curr.next = newNode;
        }
        return dummy.next;
    }

    // Helper method to print the linked list
    private static void print(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    // Helper method to convert an array to a linked list for quick testing
    private static Node convertArrtoLL(int[] arr) {
        if (arr == null || arr.length == 0)
            return null;
        Node head = new Node(arr[0]);
        Node mover = head;
        for (int i = 1; i < arr.length; i++) {
            mover.next = new Node(arr[i]);
            mover = mover.next;
        }
        return head;
    }

    public static void main(String[] args) {
        // Example: Representing numbers 342 and 465 stored in reverse order
        // Number 1: 342 -> represented as 2 -> 4 -> 3
        // Number 2: 465 -> represented as 5 -> 6 -> 4
        // Expected Sum: 807 -> represented as 7 -> 0 -> 8

        Node l1 = convertArrtoLL(new int[] { 2, 4, 3 });
        Node l2 = convertArrtoLL(new int[] { 5, 6, 4 });

        System.out.print("List 1: ");
        print(l1);

        System.out.print("List 2: ");
        print(l2);

        Node result = addNumbers(l1, l2);

        System.out.print("Result: ");
        print(result);
    }
}
