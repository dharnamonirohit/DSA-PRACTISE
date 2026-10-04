import java.util.HashSet;

public class UnionAndIntersection {
    public static void main(String[] args) {
        int arr1[] = {7,3,9};
        int arr2[] = {6,3,9,2,9,4};

        HashSet<Integer> set = new HashSet<>();

        for(int i : arr1){
            set.add(i);
        }
        for (int i : arr2) {
            set.add(i);
        }
        System.out.println("Union:- " + set);

        set.clear();

        HashSet<Integer> answer = new HashSet<>();

        for (int i : arr1) {
            set.add(i);
        }

        for(int i : arr2){
            if(set.contains(i)){
                answer.add(i);
            }
        }
        System.out.println("Intersection:- " + answer);
    }
}
