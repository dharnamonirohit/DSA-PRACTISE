import java.util.LinkedList;
import java.util.Queue;

import org.w3c.dom.Node;

public class KthLevel {
    static class Node {
        int data;
        Node left;
        Node right;

        public Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    //RECURSIVE APPROACH

    public static void klevel(Node root, int level, int k) {   // O(n)
        if (root == null) {
            return;
        }

        if (level == k) {
            System.out.print(root.data + " ");
            return;
        }
        klevel(root.left, level + 1, k);
        klevel(root.right, level + 1, k);
    }

    //ITERATIVE APPROACH

    public static void levelOrder(Node root , int k){
            if(root == null){
                return;
            }
            Queue<Node> q = new LinkedList<>();   
            q.add(root);
            q.add(null);

            int count = 1;

            while(!q.isEmpty()){
                Node node = q.remove();
                if(node == null){
                    System.out.println();
                    if(q.isEmpty()){
                        break;
                    }else{
                        q.add(null); 
                        count++;    
                    }
                }else{
                    if(count == k){
                        System.out.print(node.data + " ");
                    }
                    if(node.left != null){
                        q.add(node.left);
                    }
                    if(node.right != null){
                        q.add(node.right);
                    }

                }
            }
        }

    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);
        System.out.println("Recursive Approach: ");
        klevel(root, 1, 3);
        System.out.println();
        System.out.print("Iterative Approach: ");
        levelOrder(root, 3);
    }
}
