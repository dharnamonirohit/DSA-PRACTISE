// Node structure for Doubly Linked List
class Node {
    int data;
    Node next;
    Node prev;

    Node(int x) {
        data = x;
        next = null;
        prev = null;
    }
}

public class DeleteAllOccurrencesOfKeyinDLL {
    static Node deleteAllOccurOfX(Node head, int x){
        if (head == null)
            return head;
        Node temp = head;
        while(temp != null){
            if(temp.data == x){
                Node next = temp.next;
                Node prev = temp.prev;
                if(prev != null) {
                    prev.next = next;
                } else {
                    head = next;
                }
                if(next != null) next.prev = prev;
                temp = next;
            }else{
                temp = temp.next;
            }
        }
        return head;
    }
    
    static void printList(Node head) {

        while (head != null) {

            System.out.print(head.data);

            if (head.next != null)
                System.out.print("<->");

            head = head.next;
        }

        System.out.println();
    }

    public static void main(String[] args) {
        Node head = new Node(2);

        head.next = new Node(2);
        head.next.prev = head;

        head.next.next = new Node(10);
        head.next.next.prev = head.next;

        head.next.next.next = new Node(8);
        head.next.next.next.prev = head.next.next;

        head.next.next.next.next = new Node(4);
        head.next.next.next.next.prev = head.next.next.next;

        head.next.next.next.next.next = new Node(2);
        head.next.next.next.next.next.prev = head.next.next.next.next;

        head.next.next.next.next.next.next = new Node(5);
        head.next.next.next.next.next.next.prev = head.next.next.next.next.next;

        head.next.next.next.next.next.next.next = new Node(2);
        head.next.next.next.next.next.next.next.prev = head.next.next.next.next.next.next;

        int x = 2;

        head = deleteAllOccurOfX(head, x);

        printList(head);

        
    }
}
