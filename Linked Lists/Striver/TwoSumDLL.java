import java.util.ArrayList;

class Node {
    public int data;
    public Node next, prev;

    public Node(int val) {
        data = val;
        next = prev = null;
    }
}

public class TwoSumDLL {

    // Function to find all pairs with given sum
    public static ArrayList<ArrayList<Integer>> givenSumPairs(Node head, int target) {
        Node left = head;
        Node right = head;

        while(right.next != null){
            right = right.next;
        }

        ArrayList<ArrayList<Integer>> res = new ArrayList<>();

        while(left != right && right.next != left){
            int sum = left.data + right.data;

            if(sum == target){
                ArrayList<Integer> list = new ArrayList<>();
                list.add(left.data);
                list.add(right.data);
                res.add(list);
                left = left.next;
                right = right.prev;
            }else if(sum > target){
                right = right.prev;
            }else{
                left = left.next;
            }
        }
       

        return res;
    }

    // Insert node at end
    public static Node insert(Node head, int val) {
        Node newNode = new Node(val);

        if (head == null)
            return newNode;

        Node curr = head;

        while (curr.next != null)
            curr = curr.next;

        curr.next = newNode;
        newNode.prev = curr;

        return head;
    }

    public static void main(String[] args) {
        int[] arr = { 1, 2, 4, 5, 6, 8, 9 };

        Node head = null;

        for (int x : arr)
            head = insert(head, x);

        int target = 7;

        ArrayList<ArrayList<Integer>> ans = givenSumPairs(head, target);

        System.out.print("[");

        for (int i = 0; i < ans.size(); i++) {
            System.out.print("[" + ans.get(i).get(0) + ", "
                    + ans.get(i).get(1) + "]");
            if (i + 1 != ans.size())
                System.out.print(", ");
        }

        System.out.print("]");
    }
}