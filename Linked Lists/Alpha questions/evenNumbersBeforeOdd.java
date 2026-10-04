class evenNumbersBeforeOdd{
    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node head;
    public static Node tail;
    public static int size;

    // adding node at first
    public void addFirst(int data) { // O(1)
        Node newNode = new Node(data); // creating a new node
        size++;
        if (head == null) {
            head = tail = newNode;
            return;
        }
        newNode.next = head; // linking the new node to head
        head = newNode; // declaring the new node as head
    }

    // adding node at last
    public void addLast(int data) {
        Node newNode = new Node(data);
        size++;
        if (head == null) {
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        tail = newNode;
    }

    // printing nodes
    public void print() {
        if (head == null) {
            System.out.println("LINKED LIST IS EMPTY");
            return;
        }
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public void sort() {
        if (head == null || head.next == null) {
            return; // Empty or single node list
        }

        Node evenHead = null, evenTail = null;
        Node oddHead = null, oddTail = null;
        Node curr = head;

        // Separate even and odd nodes into two lists
        while (curr != null) {
            if (curr.data % 2 == 0) {
                // Even node
                if (evenHead == null) {
                    evenHead = evenTail = curr;
                } else {
                    evenTail.next = curr;
                    evenTail = curr;
                }
            } else {
                // Odd node
                if (oddHead == null) {
                    oddHead = oddTail = curr;
                } else {
                    oddTail.next = curr;
                    oddTail = curr;
                }
            }
            curr = curr.next;
        }

        // If no even nodes, list remains odd only
        if (evenHead == null) {
            head = oddHead;
            if (oddTail != null) {
                oddTail.next = null;
                tail = oddTail;
            }
            return;
        }

        // If no odd nodes, list remains even only
        if (oddHead == null) {
            head = evenHead;
            if (evenTail != null) {
                evenTail.next = null;
                tail = evenTail;
            }
            return;
        }

        // Connect even list to odd list
        evenTail.next = oddHead;
        oddTail.next = null;

        // Update head and tail
        head = evenHead;
        tail = oddTail;
    }

    public static void main(String[] args) {
        evenNumbersBeforeOdd ll = new evenNumbersBeforeOdd();
        ll.addLast(8); ll.addLast(12);  ll.addLast(10); 
        ll.addLast(5); 
        ll.addLast(4); 
        ll.addLast(1); 
        ll.addLast(6);
        ll.print();
        ll.sort();
        ll.print(); 

        
    }
}