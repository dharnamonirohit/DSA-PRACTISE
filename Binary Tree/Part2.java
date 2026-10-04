public class Part2 {
    static class Node{
        int data;
        Node left;
        Node right;

        public Node(int data){
            this.data = data;
            this.left = null;
            this.right  = null;
        }
    }
    static public int height(Node root){
        if(root == null){
            return 0;
        }
        int lh = height(root.left);
        int rh = height(root.right);
        return Math.max(lh, rh) + 1;
    }

    //DIAMETER OF TREE - maximum length passing from one leaf to another leaf node

    //two cases - one passing through the root node , another case is within a subtree and not passing thru root node
    //at each node we calculate the max of both cases
    // ld , rd , lh , rh , self diameter = lh + rh + 1
    // max(ld , rd , self) - calculated for every node and passed above
    // APPROACH 1 - TAKES O(N^2) 
    public static int diameter(Node root){
        if(root == null){                               
            return 0;
        }
        int ld = diameter(root.left);
        int rd = diameter(root.right);
        int lh = height(root.left);
        int rh = height(root.right);
        int selfDiameter = lh + rh + 1;
        return Math.max(selfDiameter, Math.max(ld, rd));
    }

    //APPROACH 2
    static class Info{
        int diameter;
        int height;
        public Info(int diameter , int height){
            this.diameter = diameter;
            this.height = height;
        }
    }

    public static Info diameterInfo(Node root){    // return the info class object
        if(root == null){
            return new Info(0, 0);
        }
        Info leftdiameterInfo = diameterInfo(root.left);
        Info rightdiameterInfo = diameterInfo(root.right);
        int diameter =  Math.max(Math.max(leftdiameterInfo.diameter, rightdiameterInfo.diameter), leftdiameterInfo.height + rightdiameterInfo.height + 1);
        int height = Math.max(leftdiameterInfo.height, rightdiameterInfo.height) + 1;
        return new Info(diameter, height);
    }
    
    // SUBTREE OF ANOTHER TREE

    public static boolean isIdenctical(Node node , Node subRoot){

        if(node == null && subRoot == null){                  //reached end of both trees , both are identical
            return true; 
        }else if(node == null || subRoot == null || node.data != subRoot.data){    // one tree has a null , other tree has a value , or vice versa , so it is non identical and another case is both have value but they are not matching so they are non identical
            return false;
        }            // we are checking here if subtree is non identical at any point and returing false there

        if(!isIdenctical(node.left, subRoot.left)){           //checking left subtree till we reach null or become non identical      
            return false;           
        }
        if(!isIdenctical(node.right, subRoot.right)){        //checking right subtree till we reach null or become non identical
            return false;
        }

        return true;        
    }

    public static boolean isSubTree(Node root , Node subRoot){
        if (subRoot == null)        //subtree is empty tree , which exists in the main tree also , so return true
            return true;

        if(root == null){
            return false;
        }
        if(root.data == subRoot.data){             
            if(isIdenctical(root, subRoot)){
                return true;
            }
        }
        boolean leftAns = isSubTree(root.left, subRoot);
        boolean rightAns = isSubTree(root.right, subRoot);

        return leftAns || rightAns;
        // return isSubTree(root.left, subRoot) || isSubTree(root.right, subRoot); - if leftsubtree is true , it return true and does not check right subtree
    }

    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);
        System.out.println(height(root));
        System.out.println(diameter(root));

                        //      1
                        //   /     \
                        //   2      3
                        //  / \    /  \
                        // 4   5   6   7
        System.out.println(diameterInfo(root).diameter);
        System.out.println(diameterInfo(root).height);

        //subtree

        Node subRoot = new Node(2);
        subRoot.left = new Node(4);
        subRoot.right = new Node(5);

        System.out.println(isSubTree(root, subRoot));


    }



}
