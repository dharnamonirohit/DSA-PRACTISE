
public class dll {

    static class Node{
        int data;
        Node prev;
        Node next;

        Node(int data,Node prev,Node next){
            this.data = data;
            this.prev = prev;
            this.next = next;
        }

        Node(int data){
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    private static void print(Node head){
        while(head != null){
            System.out.print(head.data + " ");
            head = head.next;
        }
        System.out.println();
    }
    
    private static Node convertArrtoLL(int[] arr) {
        if (arr == null || arr.length == 0) {
            return null;
        }

        // Step 1: Create the head (first node) of the list
        Node head = new Node(arr[0]);

        // Keep track of the last node we built, starting with the head
        Node currentNode = head;

        // Step 2: Loop through the rest of the array numbers
        for (int i = 1; i < arr.length; i++) {
            // Create a new node for the current array element
            Node newNode = new Node(arr[i]);

            // Connect the current node FORWARD to the new node
            currentNode.next = newNode;

            // Connect the new node BACKWARD to the current node
            newNode.prev = currentNode;

            // Move our tracker forward to the new node so we are ready for the next
            // iteration
            currentNode = newNode;
        }

        return head;
    }

    private static Node deleteHead(Node head){
        if(head == null || head.next == null){  //empty ll or contains one node ll
            return null;
        }
        Node prev = head;
        head = head.next;
        head.prev = null;
        prev.next = null;
        return head;
    }

    private static Node deleteTail(Node head){
        if (head == null || head.next == null) { // empty ll or contains one node ll
            return null;
        }
        Node temp = head;
        while(temp.next.next != null){
            temp = temp.next;
        }
        //temp.next.prev = null
        temp.next = null;
        return head;
    }

    private static Node deleteKthNode(Node head,int k){
        if(head == null){
            return null;
        }
        int count = 0;
        Node temp = head;
        while(temp != null){
            count++;
            if(count == k)
                break;
            temp = temp.next;
        }
        if (temp == null) {
            return head; // Or throw an exception depending on your requirement
        }
        Node prev = temp.prev;
        Node front = temp.next;
        if(prev == null){     // k = 1
            head = deleteHead(head);
            return head;
        }
        if(front == null){       // when k = last node
            head = deleteTail(head);
            return head;
        }
        

        prev.next = front;
        front.prev = prev;

        temp.next = null;
        temp.prev = null;
        return head;
    }

    private static void deleteNode(Node temp){
        Node prev = temp.prev;
        Node next = temp.next;

        if(next == null){
            prev.next = null;
            temp.prev = null;
            return;
        }
        prev.next = next;
        next.prev = prev;
        temp.next = temp.prev = null;
    }

    private  static Node insertBeforeHead(Node head,int data){
        Node newNode = new Node(data);
        // If the list is empty, the new node becomes the head
        if (head == null) {
            return newNode;
        }
        newNode.next = head;
        head.prev = newNode;
        head = newNode;
        return  head;
    }

    private static Node insertBeforeTail(Node head, int data) {
        // Edge case: empty list
        if (head == null) {
            return null;
        }

        // Edge case: single-element list (head is also the tail)
        if (head.next == null) {
            return insertBeforeHead(head, data);
        }
        Node newNode = new Node(data);
        Node temp = head;
        Node prev = head;
        while(temp.next != null){
            prev = temp;
            temp = temp.next;
        }
        prev.next = newNode;
        temp.prev = newNode;

        newNode.next = temp;
        newNode.prev = prev;
        
        return head;
    }

    private  static Node insertBeforeKthElement(Node head,int data,int k){
        Node newNode = new Node(data);
        if(head == null){
            return  newNode;
        }
        if(k == 1){
            return  insertBeforeHead(head, data);
        }
        int c = 0;
        Node temp = head;
        while(temp != null){
            c++;
            if(c == k){
                break;
            }
            temp = temp.next;
        }
        Node prev = temp.prev;
        prev.next = newNode;
        newNode.prev = prev;
        newNode.next = temp;
        temp.prev = newNode;
        return  head;
    }

    private  static  void insertBeforeNode(Node temp,int data){
        Node prev = temp.prev;
        Node newNode = new Node(data);
        prev.next = newNode;
        temp.prev = newNode;
        newNode.prev = prev;
        newNode.next = temp;
    }

    public static  Node reversedll(Node head) {
        Node temp = head;
        Node last = null;
        while (temp != null) {
            last = temp.prev;
            temp.prev = temp.next;
            temp.next = last;
            temp = temp.prev;
        }
        return last.prev;
    }

    





    public static void main(String[] args) {
        int[] arr = {12,5,6,8,10,14,30};
        Node head = convertArrtoLL(arr);
        print(head);
        head = deleteHead(head);
        print(head);
        head = deleteTail(head);
        print(head);
        head = deleteKthNode(head, 3);
        print(head);
        deleteNode(head.next.next);
        print(head);
        System.out.println();
        head = insertBeforeHead(head, 20);
        print(head);
        head = insertBeforeTail(head, 50);
        print(head);
        head = insertBeforeKthElement(head, 100, 4);
        print(head);
        insertBeforeNode(head.next.next,70);
        print(head);
        head = reversedll(head);
        print(head);
    }
}
