
class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        next = null;
    }
}

class Solution {
    public Node reverse(Node head){
        Node last = null;
        Node temp = head;

        while(temp != null){
            Node next = temp.next;
            temp.next = last;
            last = temp;
            temp = next;
        }
        return last;
    }
    public Node addOne(Node head) {
        head = reverse(head);
        Node curr = head;
        int carry = 1;

        while(curr != null && carry > 0){
            int sum = curr.data + carry;

            curr.data = sum % 10;
            carry = sum / 10;

            if(curr.next == null && carry > 0){
                Node newNode = new Node(carry);
                curr.next = newNode;
                // carry = 0;
            }
            curr = curr.next;
        }
        return reverse(head);
    }
}

public class Add1ToNumber {

    public static void main(String[] args) {

        // Sample input: 1 -> 2 -> 9
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(9);

        Solution solution = new Solution();
        head = solution.addOne(head);

        // Print the result
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data);

            if (temp.next != null) {
                System.out.print(" -> ");
            }

            temp = temp.next;
        }
    }
}
