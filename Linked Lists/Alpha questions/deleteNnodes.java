class deleteNnodes{
    static class Node{
        int data;
        Node next;
        Node(int data){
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

    public void delete(int m, int n) {
        Node temp = head;

        while (temp != null) {
            // Step 1: Skip m nodes (keep them)
            for (int i = 1; i < m && temp != null; i++) {
                temp = temp.next;
            }

            if (temp == null) {
                return; // End of list reached
            }

            // Step 2: Delete n nodes
            
            for (int i = 0; i < n && temp.next != null; i++) {
                temp.next = temp.next.next; // Skip/delete the node
                size--;
            }

            // Step 3: Move to the next segment
            temp = temp.next;
        }
    }

   
    public static void main(String[] args) {
        deleteNnodes ll = new deleteNnodes();
        for(int i = 1 ; i <= 10 ; i++){
            ll.addLast(i);
        }
        int m = 2 , n = 2;
        ll.delete(m,n);
        ll.print();
    }
}