import java.util.*;
//inbuilt data structure , java collection framework , dynamic , non primitive data types
public class classroom{
    public static void main(String[] args) {
        //ClassName ObjectName = new ClassName();
        ArrayList<Integer> list = new ArrayList<>();
        //Operations on Array Lists
        //add element O(1)
        list.add(1);
        list.add(2);
        list.add(33);
        list.add(4);
        list.add(5);
        list.add(2,5);
        System.out.println(list);
        //get element through index O(1)
        int element = list.get(2);
        System.out.println(element);
        //remove an element 
        list.remove(2);
        System.out.println(list);
        //set element at index
        list.set(2,3);
        System.out.println(list);
        //contains element 
        System.out.println(list.contains(33));
        System.out.println(list.contains(3));
        //size of arrays list
        System.out.println(list.size());
        // swap two numbers at given indices , idx1 = 1 , idx2 = 3
        int temp = list.get(1);
        list.set(1,list.get(3));
        list.set(3,temp);
        System.out.println(list);
        //sorting 
        Collections.sort(list);
        System.out.println(list); 
        Collections.sort(list,Collections.reverseOrder());
        System.out.println(list);
        //2D array lists
        ArrayList<ArrayList<Integer>>  mainList = new ArrayList<>();
        ArrayList<Integer> list1 = new ArrayList<>();
        list1.add(1); list1.add(2);
        ArrayList<Integer> list2 = new ArrayList<>();
        list2.add(3); list2.add(4);
        mainList.add(list1); mainList.add(list2);
        System.out.println(mainList);
        


        


        


    }
}