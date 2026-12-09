public class FindLoopLength {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Method to find the length of the loop
    public static int countNodesinLoop(Node head) {
        Node slow = head;
        Node fast = head;

        // Step 1: Detect if a loop exists using Slow and Fast pointers
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            // If slow and fast meet, a loop exists
            if (slow == fast) {
                int count = 0;
                do{
                    count++;
                    fast = fast.next;
                }while(slow != fast);
                
                return count;
            }
        }

        // If no loop is found, return 0
        return 0;
    }

    

    // Helper method to create a test case with a manual cycle
    public static void main(String[] args) {
        // Creating a linked list: 1 -> 2 -> 3 -> 4 -> 5
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);

        // Creating a loop: Pointing node 5 back to node 3 (Cycle length should be 3:
        // nodes 3, 4, 5)
        head.next.next.next.next.next = head.next.next;

        int loopLength = countNodesinLoop(head);
        System.out.println("Length of the loop: " + loopLength);
    }
}