public class LinkedList {
    // creating a node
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

    // adding node at specific position
    public void addMiddle(int index, int data) {
        if (index == 0) {
            addFirst(data);
            return;
        }
        Node newNode = new Node(data);
        size++;
        Node temp = head;
        Node previous = head;
        while (index != 0) {
            previous = temp;
            temp = temp.next;
            index--;
        }
        previous.next = newNode; // prev -> newNode -> temp
        newNode.next = temp;
    }

    // removing first node
    public int removeFirst() {
        if (size == 0) {
            System.out.println("linked list is empty");
            return Integer.MIN_VALUE;
        } else if (size == 1) {
            int value = head.data;
            head = tail = null;
            size = 0;
        }
        int value = head.data;
        head = head.next;
        size--;
        return value;
    }

    // removing last node
    public int removeLast() {
        if (size == 0) {
            System.out.println("linked list is empty");
            return Integer.MIN_VALUE;
        } else if (size == 1) {
            int value = head.data;
            head = tail = null;
            size = 0;
        }

        Node previous = head;
        for (int i = 0; i < size - 2; i++) {    //loop runs till the last third node
            previous = previous.next; // previous is last second node
        }

        // while(previous.next.next != null){
        //     previous = previous.next;
        // }

        int value = previous.next.data;
        previous.next = null;
        tail = previous;
        size--;
        return value;
    }

    // searching an element - iterative approach
    public int iterativeSearch(int key) {
        Node temp = head;
        int i = 0;
        while (temp != null) {
            if (temp.data == key) {
                return i;
            }
            temp = temp.next;
            i++;
        }
        return -1;
    }

    // searching an element - recursive approach

    public int helper(Node head, int key) {
        if (head == null) {
            return -1;
        }
        if (head.data == key) {
            return 1;
        }
        int index = helper(head.next, key);
        if (index == -1) {
            return -1;
        }
        return index + 1;
    }

    public int recursiveSearch(int key) {
        return helper(head, key);
    }

    // reversing a linked list
    public void reverse() {
        Node previous = null;
        Node current = tail = head;
        Node next;
        while (current != null) {
            next = current.next; // traversing forward
            current.next = previous; // linking the current node to previous node
            previous = current; // traversing
            current = next; // traversing
        }
        head = previous; // previous is the last node
    }

    // deleting nth node from the end of the linked list
    public void deleteNthNodefromEnd(int n) {
        // calculating size of the linked list
        Node temp = head;
        int size = 0;
        while (temp != null) {
            temp = temp.next;
            size++;
        }

        if (size == n) {
            head = head.next;
            return;
        }

        int previous = size - n;
        Node prev = head;
        int i = 0;

        while (i < previous) {
            prev = prev.next;
            i++;
        }
        prev.next = prev.next.next;
        return;
    }

    // checking if the linked list is plaindrome

    // Slow-Fast Approach
    public Node findMid(Node head) {
        Node slow = head; // +1
        Node fast = head; // +2
        while (fast != null && fast.next != null) { // while(1) condition runs till both conditions are true , if 0 and
                                                    // 1 => while(0) and exits from loop.
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    public boolean checkPalindrome() {
        if (head == null || head.next == null) {
            return true;
        }
        // step1 - find Mid Node i.e slow node
        Node middleNode = findMid(head);
        // step2 - reverse the 2nd half of the linked list
        Node prev = null;
        Node current = middleNode;
        Node next;
        while (current != null) {
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        // step3 - check if the first half and second half are eqaul
        Node rightHeadNode = prev; // previous is the last node of ll
        Node leftHeadNode = head;
        while (rightHeadNode != null) {
            if (leftHeadNode.data != rightHeadNode.data) {
                return false;
            }
            leftHeadNode = leftHeadNode.next;
            rightHeadNode = rightHeadNode.next;
        }
        return true;
    }

    public static void main(String args[]) {
        LinkedList ll = new LinkedList();
        // ll.addFirst(1);
        ll.addFirst(2);
        // ll.addLast(1);
        ll.addLast(2);
        ll.addFirst(3);
        ll.addLast(3);
        // ll.print();
        // ll.addMiddle(3,5);
        // ll.print();
        // System.out.println(ll.size);
        // ll.removeFirst();
        // ll.removeLast();
        // ll.print();
        // System.out.println(ll.iterativeSearch(3));
        // ll.reverse();
        // ll.print();
        // System.out.println(ll.recursiveSearch(1));
        // ll.deleteNthNodefromEnd(2);
        ll.print();
        System.out.println(ll.checkPalindrome());
    }
}