public class intro {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    
    private static Node convertArrtoLL(int[] arr) {
        if (arr == null || arr.length == 0)
            return null;

        Node head = new Node(arr[0]);
        Node mover = head;

        for (int i = 1; i < arr.length; i++) {
            Node temp = new Node(arr[i]);
            mover.next = temp;
            mover = temp;
        }
        return head;
    }

    private static void print(Node head){
        while(head != null){
            System.out.println(head.data + " ");
            head = head.next;
        }
        System.out.println();
    }

    private static int lengthLL(Node head){
        int count = 0;
        Node temp = head;
        while(temp != null){
            count++;
            temp = temp.next;
        }
        return count;
    }


    private static Node removedHead(Node head){
        if(head == null) return head;
        head = head.next;
        return head;
    }

    private static Node removeTail(Node head){
        if(head == null || head.next == null){
            return null;
        }
        Node temp = head;
        while(temp.next.next != null){
            temp = temp.next;
        }
        temp.next = null;
        return head;
    }

    private static Node removeNthNode(Node head , int n){
        if(head == null){
            return head;
        }
        if(n == 1){
            return head.next;
        }
        int count = 0;
        Node temp = head;
        Node prev = null;
        while(temp != null){
            count++;
            if(count == n){
                prev.next = prev.next.next;
                break;
            }
            prev = temp;
            temp = temp.next;
        }
        return head;
    }


    private static Node removeElement(Node head, int n) {
        if (head == null) {
            return head;
        }
        if (head.data == n) {
            return head.next;
        }
        Node temp = head;
        Node prev = null;
        while (temp != null) {
            if (temp.data == n) {
                prev.next = prev.next.next;
                break;
            }
            prev = temp;
            temp = temp.next;
        }
        return head;
    }

    private static Node insertAtBeggining(Node head , int n){
        Node node = new Node(n);
        node.next = head;
        head = node;
        return head;
    }

    private static Node insertAtEnd(Node head , int n){
        if(head == null){
            return new Node(n);
        }
        Node temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
        temp.next = new Node(n);
        return head;
    }

    private static Node insertPosition(Node head,int k,int el){
        if(head == null){
            if(k == 1){
                return new Node(el);
            }else{
                return head;
            }
        }
        if(k == 1){
            head = insertAtBeggining(head, el);
            return head;
        }
        int count = 0;
        Node temp = head;
        while(temp != null){
            count++;
            if(count == (k-1)){
                Node newNode = new Node(el);
                newNode.next = temp.next;
                temp.next = newNode;
                break;
            }
            temp = temp.next;
        }
        return head;
    }

    private static Node insertBeforeValue(Node head,int val,int el){
        if(head == null){
            return head;
        }
        if(head.data == val){
            head = insertAtBeggining(head, el);
            return head;
        }
        Node temp = head;
        while(temp.next != null){   //stop at the last node
            if(temp.next.data == val){
                Node newNode = new Node(el);
                newNode.next = temp.next;
                temp.next = newNode;
                return head;
            }
            temp = temp.next;
        }
        return head;
    }
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4 , 5 , 6, 7};
        Node head = convertArrtoLL(arr);

        // Printing the head data
        System.out.println("Head data: " + head.data);

        // Traversal of linked list
        System.out.println("Traversal:");
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
        // Length of linked list
        System.out.println("Length:");
        System.out.println(lengthLL(head));

        // Remove head
        System.out.println("Remove head:");
        head = removedHead(head);
        print(head);

        // Remove tail 
        System.out.println("Remove tail:");
        head = removeTail(head);
        print(head);

        //remove kth node from the ll
        print(head);
        System.out.println("Remove NTH Node: ");
        head = removeNthNode(head, 3);
        print(head);

        //remove element
        print(head);
        head = removeElement(head, 5);
        print(head); 

        head = insertAtBeggining(head, 100);
        print(head);

        head = insertAtEnd(head, 100);
        print(head);

        head = insertPosition(head, 4, 4);
        print(head);

      

        head = insertBeforeValue(head, 6, 5);
        print(head);
       

     



        


    }
}