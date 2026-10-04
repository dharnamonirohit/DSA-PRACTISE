class Node {
    int data;
    Node next;
    Node prev;

    Node(int val) {
        data = val;
        next = null;
        prev = null;
    }
}

class DoublyLinkedList {
    Node head;

    // Function to add a node at the end (helper function)
    public void append(int val) {
        Node newNode = new Node(val);
        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
        newNode.prev = temp;
    }

    // Function to print the list (helper function)
    public void display() {
        Node temp = head;
        System.out.print("Forward: ");
        while (temp != null) {
            System.out.print(temp.data + " <-> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // ==========================================
    // REVERSE METHOD IMPLEMENTATION
    // ==========================================
    public void reverse() {
        if (head == null || head.next == null) {
            return; // Empty list or single node, no need to reverse
        }

        Node current = head;
        Node temp = null;

        // Traverse the list and swap next and prev pointers for every node
        while (current != null) {
            temp = current.prev;
            current.prev = current.next;
            current.next = temp;

            // Move to the next node in the original order (which is now stored in
            // current.prev)
            current = current.prev;
        }

        // After the loop, 'temp' will be pointing to the prev of the last node
        // processed,
        // so the new head will be the node just before temp's original position (i.e.,
        // temp.prev)
        if (temp != null) {
            head = temp.prev;
        }
    }
}

public class reversedll {
    public static void main(String[] args) {
        DoublyLinkedList dll = new DoublyLinkedList();

        // Creating a sample list: 1 <-> 2 <-> 3 <-> 4 <-> 5
        dll.append(1);
        dll.append(2);
        dll.append(3);
        dll.append(4);
        dll.append(5);

        System.out.println("Original List:");
        dll.display();

        // Reversing the list using your method
        dll.reverse();

        System.out.println("\nReversed List:");
        dll.display();
    }
}