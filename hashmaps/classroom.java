
//hash map has key value pairs , keys are unique , unordered
import java.util.*;

public class classroom {
    public static void main(String[] args) {
        HashMap<String, Integer> hm = new HashMap<>();
        // hashmap operations
        hm.put("india", 100);
        hm.put("china", 200);
        hm.put("japan", 300);
        System.out.println(hm);
        int value = hm.get("india");
        System.out.println(value);
        System.out.println(hm.containsKey("china"));
        hm.remove("china");
        System.out.println(hm);

        // hashmap iterartions
        Set<String> keys = hm.keySet();
        for (String k : keys) {
            System.out.println("key = " + k + " , value = " + hm.get(k));
        }

        // entry set function
        Set<Map.Entry<String, Integer>> values = hm.entrySet();
        for (Map.Entry<String, Integer> v : values) {
            System.out.println(v);
        }
        // implementation of hashmap
        // array of linked lists , hash function returns an index for the array, each
        // array contains linked list of elements which contains nodes
        // n = total no of nodes , N = size of the array , lambda = n/N , O(lambda) , it is the time taken to add a value in hashmap.
        // lambda should be less than a
        // constant k which is a threshold value. if lambda>k i.e if no of nodes (n)
        // increase , reshashing occurs with twice the size of array


        LinkedHashMap<String,Integer> lhm = new LinkedHashMap<>();
        lhm.put("india", 100);
        lhm.put("china", 200);
        lhm.put("japan", 300);
        System.out.println(lhm);

        // maintains the insertion order , uses doubly linked list for implementation

        TreeMap<String,Integer> thm = new TreeMap<>();

        thm.put("india", 100);
        thm.put("china", 200);
        thm.put("japan", 300);

        System.out.println(thm);

        // maintains sorted order - based on the key , uses red black trees for implementation. 

        HashSet<Integer> set = new HashSet<>();
        set.add(1); 
        set.add(1); 
        set.add(2); set.add(3); 
        set.add(4);

        System.out.println(set);

        set.remove(1);
        System.out.println(set.contains(1));

        //unordered , unique , null values allowed , uses hashmap internally - stores random values for keys 
        
        // Iterators on HashSet
        Iterator it = set.iterator();
        while(it.hasNext()){
            System.out.print(it.next()  + " ");
        }

        System.out.println();

        //for-each loop

        for(Integer i : set){
            System.out.print(i + " ");
        }

        //Linked HashSet - ordered , using doubly LL 
        //TreeSet - null values are not allowed , maintains sorted order , O(logn) operations
    }
}
