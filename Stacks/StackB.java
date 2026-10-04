import java.util.ArrayList;
public class StackB{
    //STACKS USING ARRAY LISTS
    // static class Stack {
    //     static ArrayList<Integer> list = new ArrayList<>();
    //     public static boolean isEmpty(){
    //         return list.size() == 0;
    //     }
    //     //PUSH OPERATION
    //     public static void push(int data){
    //         list.add(data);
    //     }
    //     //POP OPERATION
    //     public static int pop(){
    //         if(isEmpty()){
    //             return -1;
    //         }
    //         int top = list.get(list.size() - 1);
    //         list.remove(list.size()-1);
    //         return top;
    //     }
    //     //PEEK OPERATION
    //     public static int peek(){
    //         if (isEmpty()) {
    //             return -1;
    //         }
    //         return list.get(list.size() - 1); 
    //     }
    // }


    //STACKS USING LINKED LISTS 
    static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    static class Stack{
        public static Node head = null;
        public  boolean isEmpty(){
            return head == null;
        }
        //PUSH OPERATION
        public void push(int data){
            Node newNode = new Node(data);
            if(head == null){
                head = newNode;
                return;
            }
            newNode.next = head;
            head = newNode;
        }
        //POP OPERATION
        public int pop(){
            if(isEmpty()){
                return -1;
            }
            int top = head.data;
            head = head.next;
            return top;
        }
        //PEEK OPERATION
        public int peek(){
            if(isEmpty()){
                return -1;
            }
            return head.data;
        }

    }
    public static void main(String[] args) {
        Stack s = new Stack();
        s.push(1);
        s.push(2);
        s.push(3);
        while (!s.isEmpty()) {
            System.out.println(s.peek());
            s.pop();
        }
    }
}