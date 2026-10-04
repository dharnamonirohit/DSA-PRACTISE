import java.util.LinkedList;
public class intersectionOfTwoLL {
    static class Node {
        int data;
        Node next;

        Node(int d) {
            data = d;
            next = null;
        }
    }

    public static Node getIntersection(Node head1,Node head2){
        int len1 = getLength(head1);
        int len2 = getLength(head2);
        int difference = Math.abs(len1 - len2);

        if(len1 > len2){
            for(int i = 0 ; i < difference ; i++){
                head1 = head1.next;
            }
        }else{
            for(int i = 0 ; i < difference ; i++){
                head2 = head2.next;
            }
        }

        while(head1 != null && head2 != null){
            if(head1 == head2){
                return head1;
            }
            else{
                head1 = head1.next;
                head2 = head2.next;     
            }
        }
        return null;
    }

    public static int getLength(Node head) {
        int count = 0;
        Node current = head;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }

    public static void main(String[] args) {
        // Create two separate linked lists

        // List 1: 10 -> 20 -> 30
        Node head1 = new Node(10);
        head1.next = new Node(20);
        head1.next.next = new Node(30);

        // List 2: 15 -> 25
        Node head2 = new Node(15);
        head2.next = new Node(25);

        // Create common nodes: 40 -> 50 -> 60
        Node common = new Node(40);
        common.next = new Node(50);
        common.next.next = new Node(60);

        // Attach the common part to both lists to form intersection
        head1.next.next.next = common; // 10 -> 20 -> 30 -> 40 -> 50 -> 60
        head2.next.next = common; // 15 -> 25 -> 40 -> 50 -> 60

        Node intersection = getIntersection(head1, head2);
        if (intersection != null) {
            System.out.println("Intersection point data: " + intersection.data);
        } else {
            System.out.println("No intersection found");
        }

    }
}


// find the diffrence in length between the two linked lists and make them eqaul , and traverse both linked lists and compare both ll nodes 
    

