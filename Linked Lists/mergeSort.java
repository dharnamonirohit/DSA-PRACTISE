
import java.util.LinkedList;
public class mergeSort {
    public static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }

    void addFirst(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    void print() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static Node head;
    //for getting the middle node 
    private Node getMid(Node head){
        Node slow = head;
        Node fast = head.next;    //to get the last node of the left half of the array
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
    
    private Node merge(Node leftHead , Node rightHead){
        Node mergedLL = new Node(-1);
        Node temp = mergedLL;

        while(leftHead != null && rightHead != null){
            if(leftHead.data <= rightHead.data){
                temp.next = leftHead;    //link the lefthead node to temp
                leftHead = leftHead.next;  //update lefthalf linkedlist ie ++ (traversing of left half)
                temp = temp.next;         //update temp linkedlist 
            }
            else{
                temp.next = rightHead;
                rightHead = rightHead.next;
                temp = temp.next;
            }
        }
        while(leftHead != null){      //for leftover elements in the left half of ll
            temp.next = leftHead;
            leftHead = leftHead.next;
            temp = temp.next;
        }
        while(rightHead != null){        ////for leftover elements in the right half of ll
            temp.next = rightHead;
            rightHead = rightHead.next;
            temp = temp.next;
        }
        return mergedLL.next;
    }


    public Node mergesort(Node head){
        if(head.next == null || head == null){
            return head;
        }
        //to find middle node
        Node mid = getMid(head);
        // apply mergeSort on left half and right half 
        Node rightHead = mid.next;
        mid.next = null;
        Node leftHalf = mergesort(head);
        Node rightHalf = mergesort(rightHead);
        //merge both halves 
        return merge(leftHalf, rightHalf);
    }
   
    public static void main(String[] args) {
        mergeSort ll = new mergeSort();
        ll.addFirst(2); ll.addFirst(1); ll.addFirst(0); ll.addFirst(5); ll.addFirst(4); ll.addFirst(3);
        ll.print();
        ll.head = ll.mergesort(ll.head);
        ll.print();
        
    }
    
}
