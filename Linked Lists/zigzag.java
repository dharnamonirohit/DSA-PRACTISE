
import java.util.*;

class zigzag{
    public static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }

    public static Node head;
    public static Node tail;
    public static int size;

    public void addFirst(int data){     //O(1)
        Node newNode = new Node(data);  // creating a new node 
        size++;
        if(head == null){
            head = tail = newNode;
            return;
        }
        newNode.next = head;  //linking the new node to head 
        head = newNode;       // declaring the new node as head   
    }

    //adding node at last
    public void addLast(int data){
        Node newNode = new Node(data);
        size++;
        if(head == null){
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        tail = newNode;
    }

    public void print(){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.println("null");
    }
        public void zigZag(){
            // find middle node 
            Node slow = head;
            Node fast = head.next;
            while(fast != null && fast.next != null){
                slow = slow.next;
                fast = fast.next.next;
            }
            Node mid = slow;
            //reverse 2nd half of linked list 
            Node curr = mid.next;   // last node of the left half of the linked list 
            mid.next = null;
            Node prev = null;
            Node next;
            while(curr != null){
                next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = next;
            }
            Node left = head;
            Node right = prev; // first node in the right half of ll
            Node nextL , nextR;
        
            //mereging alternate nodes - update next nodes and link the nodes
            while(left != null && right != null){
                nextL = left.next;   //update next left 
                left.next = right;    //link the current left node to the right current node
                nextR = right.next;   //update next right
                right.next = nextL;    //link the  current right node  to next left

                left = nextL;      //update current left node
                right = nextR;     //update current right node
            }
        }
        public static void main(String[] args) {
            zigzag ll = new zigzag();
            ll.addLast(1); ll.addLast(2); ll.addLast(3); ll.addLast(4); ll.addLast(5); 
            ll.print();
            ll.zigZag();
            ll.print();

    }
}