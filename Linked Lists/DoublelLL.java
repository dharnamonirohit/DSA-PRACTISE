public class DoublelLL {
    public class Node{
        int data;
        Node prev;
        Node next;
        public Node(int data){
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }
    public static Node head;
    public static Node tail;
    public static int size;

    public void addFirst(int value){
        Node newNode = new Node(value);
        size++;
        if(head == null){
            head = tail = null;
            return;
        }
        newNode.next = head;
        head.prev = newNode;
        head = newNode;
    }

    public int addLast(int data) {
    Node newNode = new Node(data);
    size++;
    
    // Store previous tail data BEFORE updating tail, with null check
    int previousValue;
    if (tail == null) {
        previousValue = -1; // or throw exception, or use a default value
    } else {
        previousValue = tail.data;
    }
    
    if (head == null) {
        head = tail = newNode;
    } else {
        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;
    }
    
    return previousValue;
}
    public void print(){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data + "<->");
            temp = temp.next;
        }
        System.out.println("null");
    }
    public int removeFirst(){
        if(head == null){
            System.out.println("double ll is empty");
        }
        if(size == 1){
            int value = head.data;
            head = tail = null;
            size--;
            return value;
        }
        int value = head.data;
        head = head.next;
        head.prev = null;
        size--;
        return value;
    }

    public int removeLast(){
        if(head == null){
            System.out.println("double ll is empty");
        }
        if(size == 1){
            int value = head.data;
            head = tail = null;
            size--;
            return value;
        }
        int value = tail.data;
        tail.prev.next = null;
        tail = tail.prev;
        size--;
        return value;
    }

    void reverse(){
        Node curr = head;
        Node prev = null;
        Node next;
        while(curr != null){
            next = curr.next;
            curr.next = prev;
            curr.prev = next;
            prev = curr;
            curr = next; 
        }
        head = prev;
    }


    public static void main(String[] args) {
        DoublelLL ll = new DoublelLL();
        ll.addLast(10);
        ll.addFirst(8);
        ll.addFirst(23);
        ll.addLast(45);
        ll.print();
        ll.removeFirst();
        ll.removeLast();
        ll.reverse();
        ll.print();
    
        
    }
}
