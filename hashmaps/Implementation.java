import java.util.*;
public class Implementation {
    static class HashMap<K,V> {
        private class Node{
            K key;
            V value;

            public Node(K key , V value){
                this.key = key;
                this.value = value;
            }
        }

        private int n;
        private int N;
        private LinkedList<Node> buckets[];

        
        @SuppressWarnings("unchecked")
        public HashMap(){
            this.N = 4;
            this.buckets = new LinkedList[4];

            for(int i = 0 ; i < 4 ; i++){
                this.buckets[i] = new LinkedList<>();
            }
        }

        private int hashFunction(K key) {
            int hc = key.hashCode();
            return Math.abs(hc) % N;  // hash code can give 6-7 digit number , but bucket size is 4 , so we need indices 0-3.
        }

        private int SearchInLL(K key , int bucketIndex){     // checks if there already exists the key in hashmap at given bucket index and return it's index
            LinkedList<Node> list = buckets[bucketIndex];
            int di = 0;

            for(int i = 0 ; i < list.size() ; i++){           
                Node node = list.get(i);
                if(node.key == key){
                    return di;
                }
                di++;
            }
            return -1;
        }
        @SuppressWarnings("unchecked")
        private void reshash(){
            LinkedList<Node> oldBuck[] = buckets;
            buckets = new LinkedList[N*2];
            N = 2 * N;
            for(int i = 0 ; i < buckets.length ; i++){
                buckets[i] = new LinkedList<>();
            }

            for(int i = 0 ; i < oldBuck.length ; i++){
                LinkedList<Node> ll = oldBuck[i];
                for(int j = 0 ; j < ll.size() ; i++){
                    Node node = ll.remove();
                    put(node.key, node.value);
                }
            }
        }

        public void put(K key , V value){
            int bucketIndex = hashFunction(key);   
            int dataIndex = SearchInLL(key,bucketIndex);

            if(dataIndex != -1){                               //there is already the key in hashmap,just replace its value
                Node node = buckets[bucketIndex].get(dataIndex);
                node.value = value;
            }else{
                buckets[bucketIndex].add(new Node(key, value));         //add a new key and value in hashmap
                n++;
            }

            double lamba = (double)n/N;
            if(lamba > 2.0){
                reshash();
            }
        }

        public boolean contains(K key){
            int bucketIndex = hashFunction(key);
            int dataIndex = SearchInLL(key, bucketIndex);

            if(dataIndex != -1){
                return true;
            }
            return false;
        }

        public V get(K key){
            int bucketIndex = hashFunction(key);
            int dataIndex = SearchInLL(key, bucketIndex);

            if (dataIndex != -1) { 
                Node node = buckets[bucketIndex].get(dataIndex);
                return node.value;
            } else {
                return null;
            }
        }

        public V remove(K key){
            int bucketIndex = hashFunction(key);
            int dataIndex = SearchInLL(key, bucketIndex);

            if (dataIndex != -1) { 
                Node node = buckets[bucketIndex].remove(dataIndex);
                n--;
                return node.value;
            } else {
                return null;
            }
        }

        public ArrayList<K> keySet(){
            ArrayList<K> keys = new ArrayList<>();
            for(int i = 0 ; i < buckets.length ; i++){
                LinkedList<Node> ll = buckets[i];
                for(Node node : ll){
                    keys.add(node.key);
                }
            }
            return keys;
        }

        public boolean isEmpty(){
            return n == 0;
        }
    }

    public static void main(String[] args) {
        HashMap<String,Integer> map = new HashMap<>();
        map.put("rohit", 10);
        map.put("rohith", 20);
        map.put("rohi", 30);
        map.put("roh", 40);

        ArrayList<String> keys = map.keySet();

        for(String key : keys){
            System.out.println(key);
        }

        System.out.println(map.get("rohit"));

        System.out.println(map.remove("rohi"));

        System.out.println(map.get("rohi"));

        // Special Note - hashmap have worst case time complexity O(n) , when the hash function returns the same bucket index for every key , even though it is rare , it is possible

    }
}
