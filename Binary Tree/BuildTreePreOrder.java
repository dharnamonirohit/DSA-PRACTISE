import java.util.LinkedList;
import java.util.Queue;

public class BuildTreePreOrder {
    static class Node{
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
    static class BinaryTree{
        static int idx = -1;
        public static Node buildTree(int nodes[]){
            idx++;
            if(nodes[idx] == -1){
                return null;
            }
            Node newNode = new Node(nodes[idx]);
            newNode.left = buildTree(nodes);
            newNode.right = buildTree(nodes);

            return newNode;
        }

        public static void preOrder(Node root){       //root -> left -> right
            if(root == null){
                return;
            }
            System.out.print(root.data + " ");
            preOrder(root.left);
            preOrder(root.right);
        }

        public static void inOrder(Node root) {        //left -> root -> right
            if (root == null) {
                return;
            }
            inOrder(root.left);
            System.out.print(root.data + " ");
            inOrder(root.right);
        }
        
        public static void postOrder(Node root) {     // left -> right -> root
            if (root == null) {
                return;
            }
            postOrder(root.left);
            postOrder(root.right);
            System.out.print(root.data + " ");
        }
        
        // LEVEL ORDER TRAVERSAL - add root and null in queue ,till the queue is empty , remove element (print it) from  queue and  add its children in queue 
        // here , null acts as next line , after adding the children , you will add a null 
        // 1 , null , 2 , 3 , null , 4 , 5 , 6 , null 
        public static void levelOrder(Node root){
            if(root == null){
                return;
            }
            Queue<Node> q = new LinkedList<>();   
            q.add(root);
            q.add(null);

            while(!q.isEmpty()){
                Node node = q.remove();
                if(node == null){
                    System.out.println();
                    if(q.isEmpty()){
                        break;
                    }else{
                        q.add(null);      // add null after adding a parent's children , marking null as end line for the next level
                    }
                }else{
                    System.out.print(node.data + " ");
                    if(node.left != null){
                        q.add(node.left);
                    }
                    if(node.right != null){
                        q.add(node.right);
                    }

                }
            }
        }

//          Every time you encounter null,you know:
//          Current level is finished.
//          Print a newline.
//          If there are more nodes, insert another null to mark the end of the next level.
        
        // HEIGHT OF BINARY TREE
        public static int height(Node root){
            if(root == null){
                return 0;
            }
            int lh = height(root.left);       // calculate height of left part
            int rh = height(root.right);      // calculate height of right part
            int height = Math.max(lh, rh) + 1;  // max of both sides + 1 gives height of a node  , from bottom , height is calculated by passing it  above 
            return height;
        }

        //
        public static int countNodes(Node root) {
            if (root == null) {
                return 0;
            }
            int lc = height(root.left); // calculate count of left part
            int rc = height(root.right); // calculate count of right part
            int count = lc + rc + 1; // calulates the no of child nodes at every node , from bottom , count is calculated by passing the value above
            return count;
        }

        // SUM OF NODES
        public static int sum(Node root) {
            if (root == null) {
                return 0;
            }
            int ls = sum(root.left); // calculate height of left part
            int rs = sum(root.right); // calculate height of right part
            int sum = ls + rs +  root.data; // max of both sides + 1 gives height of a node , from bottom , height is
                                               // calculated by passing it above
            return sum;
        }
    }
    public static void main(String[] args) {
        int nodes[] = {1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        BinaryTree tree = new BinaryTree();
        Node root = tree.buildTree(nodes);
        System.out.println("Root Node: ");
        System.out.println(root.data);
        System.out.println("PreOrder Traversal: ");
        tree.preOrder(root);
        System.out.println();
        System.out.println("InOrder Traversal: ");
        tree.inOrder(root);
        System.out.println();
        System.out.println("PostOrder Traversal: ");
        tree.postOrder(root);
        System.out.println();
        System.out.println("LevelOrder Traversal: ");
        tree.levelOrder(root);
        System.out.println("Height is: " + tree.height(root));

        


        //         1
        //       /   \
        //      2     3
        //    / \      \
        //   4   5      6


        // PRE ORDER
                // 1
                // ├─ 2
                // │  ├─ 4
                // │  │  ├─ null
                // │  │  └─ null
                // │  └─ 5
                // │     ├─ null
                // │     └─ null
                // └─ 3
                // ├─ null
                // └─ 6
                //     ├─ null
                //     └─ null

        // IN ORDER
        // inOrder(1)
        // |
        // ├─ inOrder(2)
        // |  |
        // |  ├─ inOrder(4)
        // |  |  |
        // |  |  ├─ inOrder(null) → -1
        // |  |  ├─ print 4
        // |  |  └─ inOrder(null) → -1
        // |  |
        // |  ├─ print 2
        // |  |
        // |  └─ inOrder(5)
        // |     |
        // |     ├─ inOrder(null) → -1
        // |     ├─ print 5
        // |     └─ inOrder(null) → -1
        // |
        // ├─ print 1
        // |
        // └─ inOrder(3)
        //    |
        //    ├─ inOrder(null) → -1
        //    ├─ print 3
        //    └─ inOrder(6)
        //       |
        //       ├─ inOrder(null) → -1
        //       ├─ print 6
        //       └─ inOrder(null) → -1
        

        // POST ORDER

                // postOrder(1)
                // │
                // ├── postOrder(2)
                // │   ├── postOrder(4)
                // │   │   └── print 4
                // │   ├── postOrder(5)
                // │   │   └── print 5
                // │   └── print 2
                // │
                // ├── postOrder(3)
                // │   ├── null
                // │   ├── postOrder(6)
                // │   │   └── print 6
                // │   └── print 3
                // │
                // └── print 1

        // HEIGHT 

        // height(1)
        // │
        // ├── height(2)
        // │   │
        // │   ├── height(4)
        // │   │   ├── height(null) → 0
        // │   │   └── height(null) → 0
        // │   │
        // │   │   return max(0,0)+1 = 1
        // │   │
        // │   └── height(5)
        // │       ├── height(null) → 0
        // │       └── height(null) → 0
        // │
        // │       return max(0,0)+1 = 1
        // │
        // │   return max(1,1)+1 = 2
        // │
        // └── height(3)
        //     │
        //     ├── height(null) → 0
        //     │
        //     └── height(6)
        //         ├── height(null) → 0
        //         └── height(null) → 0

        //         return max(0,0)+1 = 1

        //     return max(0,1)+1 = 2

        // return max(2,2)+1 = 3
    }
}
