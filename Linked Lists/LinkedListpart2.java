public class LinkedListpart2 {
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

    //Floyd's Cycle Finding Algorithm - slow fast pointer approach
    public static boolean isCycle(){
        Node slow = head;
        Node fast = head;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
            if(slow == fast){          //both pointers can meet at any part in the linked list
                return true;  //cycle exits 
            }
        }
        return false;  //cycle does not exist 
    }

    //Remove a Cycle in Linked List
    public static void removeCycle(){
        // step1 - check if the cycle exists and to get access to the fast node , the point where fast and slow meet so that we confirm that loop exists
        Node slow = head;
        Node fast = head;
        boolean cycle = false;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
            if(slow == fast){
                cycle = true;
                break;
            }
        }
        if(cycle == false){
            return;
        }
          
        //initialise slow to head and increment both slow and fast by one , they meet at a point where the loop starts , and break the link of the previous node of the fast node
        slow = head;
        Node previous = null;
        while(slow != fast){
            slow = slow.next;
            previous = fast;
            fast = fast.next;
        }
        previous.next = null;
    }

    public static void main(String[] args) {
        head = new Node(1);
        Node temp = new Node(2);
        head.next = temp;
        head.next.next = new Node(3);
        head.next.next.next = temp;
        System.out.println(isCycle()); 
        removeCycle();
        System.out.println(isCycle());
    }
}
