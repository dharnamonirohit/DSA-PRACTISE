public class swapNodes {
        static class Node {
            int data;
            Node next;

            Node(int data) {
                this.data = data;
                this.next = null;
            }
        }

        public static Node tail;
        public static Node head;
        public static int size;

        public void addLast(int data) {
            Node newNode = new Node(data);
            size++;
            if (head == null) {
                head = tail = newNode;
                return;
            }
            tail.next = newNode;
            tail = newNode;
        }

        public void print() {
            if (head == null) {
                System.out.println("LINKED LIST IS EMPTY");
                return;
            }
            Node temp = head;
            while (temp != null) {
                System.out.print(temp.data + " -> ");
                temp = temp.next;
            }
            System.out.println("null");
        }

        public void swapNodes(int x,int y){
            Node temp = head;
            Node temp1 = null,temp2 = null, prev = null , prev1 = null  , prev2 = null;
            while(temp != null){
                if(temp.data == x){
                    temp1 = temp;
                    prev1 = prev;
                }
                if(temp.data == y){
                    temp2 = temp;
                    prev2 = prev;
                }
                prev = temp;
                temp = temp.next;
            }

            
            //edge case 
            if(prev1 != null){
                prev1.next = temp2;
            }else{
                head = temp2;
            }
            if (prev2 != null) {
                prev2.next = temp1;
            } else {
                head = temp1;
            }
            
            Node temporary = temp2.next;
            temp2.next = temp1.next;
            temp1.next = temporary;
        }
        public static void main(String[] args) {
            swapNodes ll = new swapNodes();
            for (int i = 1; i <= 10; i++) {
                ll.addLast(i);
            }
            int m = 10 , n = 1;
            ll.swapNodes(m,n);
            ll.print();
        }
    }
    

