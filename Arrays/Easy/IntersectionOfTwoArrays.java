import java.util.ArrayList;
import java.util.Arrays;

public class IntersectionOfTwoArrays {
    public static ArrayList<Integer> findIntersection(int arr1[] , int arr2[]){
        ArrayList<Integer> res = new ArrayList<>();
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        int i = 0 , j = 0;
        while (i < arr1.length && j < arr2.length) {
            if (arr1[i] < arr2[j]) {
                i++;
            } else if (arr2[j] < arr1[i]) {
                j++;    
            } else {
                if (res.size() == 0 || arr1[i] != res.get((res.size() - 1))) {
                    res.add(arr1[i]);
                }
                i++;
                j++;
            }
        }
    
        return res;
    }
    
    public static void main(String[] args) {
         int a[] = { 1, 1, 2, 2, 2, 4 };
        int b[] = { 2, 2, 4, 4 };

        ArrayList<Integer> res = findIntersection(a, b);

        for (int i = 0; i < res.size(); i++)
            System.out.print(res.get(i) + " ");
    }
}
