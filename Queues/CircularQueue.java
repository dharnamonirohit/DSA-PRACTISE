
public class CircularQueue {
    static class circularqueue{
        static int arr[];
        static int size;
        static int rear;
        static int front;
        circularqueue(int n){
            arr = new int[n];
            size = n;
            rear = -1;
            front = -1;
        }
        public boolean isEmpty(){
            return rear == -1 && front == -1;
        }
        public boolean isFull(){
            return (rear+1) % size == front;
        }
        public void add(int data){
            if(isFull()){
                System.out.println("array is full");
                return;
            }
            if(front == -1){    //when adding first element we need to update front
                front = 0;
            }

            rear = (rear+1)%size;
            arr[rear] = data;
        }

        public int remove(){
            if(isEmpty()){
                System.out.println("array is empty");
                return -1;
            }
            int result = arr[front];
            if(front == rear){             //for the last element left out in the queue 
                front = rear = -1;
            }
            else{
                front = (front + 1) % size;
            }
            return result;
        }
        
        public int peek() {
            return arr[front];
        }
    }
    public static void main(String[] args) {
        circularqueue q = new circularqueue(4);
        q.add(1); 
        q.add(2); 
        q.add(3); 
        System.out.println(q.remove());
        q.add(4); 
        System.out.println(q.remove());
        q.add(5);
        while(!q.isEmpty()) {
            System.out.println(q.peek());  
            q.remove();
        }

    }
}
