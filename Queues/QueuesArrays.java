public class QueuesArrays {
    static class queue{
        static int arr[];
        static int size;
        static int rear;

        queue(int n){
            arr = new int[n];
            size = n;
            rear = -1;
        }
        public static boolean isEmpty(){
            return rear == -1;
        }
        public  void add(int data){
            if(rear == size-1){
                System.out.println("array is full");
                return;
            }
            rear++;
            arr[rear] = data;
        }
        public  int remove(){
            if(rear == -1){
                System.out.println("array is empty");
                return -1;
            }
            int front = arr[0];
            for(int i = 0 ; i < rear ; i++){
                arr[i] = arr[i+1];
            }
            return front;
        }
        public  int peek(){
            return arr[0];
        }
    }
    public static void main(String[] args) {
        queue q = new queue(4);
        q.add(1); 
        q.add(2); 
        q.add(3); 
        q.add(4);
        for(int i = 0 ; i < 4 ; i ++){
            System.out.println(q.remove());
        }
        
    }
}