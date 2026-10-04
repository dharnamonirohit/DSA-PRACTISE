import java.util.ArrayList;

public class MergeTwoSortedArrays {
    public static ArrayList<Integer> findUnion(int arr1[], int arr2[]){
        int i = 0, j = 0;
        ArrayList<Integer> res = new ArrayList<>();
        while (i < arr1.length && j < arr2.length) {
            if (arr1[i] < arr2[j]) {
                if (res.size() == 0 || arr1[i] != res.get((res.size() - 1))) {
                    res.add(arr1[i]);
                }
                i++;
            } else if (arr2[j] < arr1[i]) {
                if (res.size() == 0 || arr2[j] != res.get((res.size() - 1))) {
                    res.add(arr2[j]);
                }
                j++;
            } else {    
                if (res.size() == 0 || arr1[i] != res.get((res.size() - 1))) {   
                    res.add(arr1[i]);
                }
                i++;
                j++;
            }
        }
        while (i < arr1.length) {
                if (res.size() == 0 || arr1[i] != res.get((res.size() - 1))) {
                    res.add(arr1[i]);
                }
                i++;
            }
        while (j < arr2.length) {
                if (res.size() == 0 || arr2[j] != res.get((res.size() - 1))) {
                    res.add(arr2[j]);
                }
                j++;
            }
            return res;
        }

    
    

    public static void main(String[] args) {
        int a[] = { 1, 1, 2, 2, 2, 4 };
        int b[] = { 2, 2, 4, 4 };

        ArrayList<Integer> res = findUnion(a, b);

        for (int i = 0; i < res.size(); i++)
            System.out.print(res.get(i) + " ");
    }
}
