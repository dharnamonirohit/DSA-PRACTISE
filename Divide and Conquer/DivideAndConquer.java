public class DivideAndConquer{
    public static void printArray(int arr[]){
        for(int i = 0 ; i < arr.length ; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void mergeSort(int arr[], int si , int ei){
        if(si >= ei){
            return;
        }
        int mid = si + (ei - si) / 2;
        mergeSort(arr,si,mid);   //left part                    
        mergeSort(arr,mid+1,ei);  //right part
        merge(arr,si,ei,mid);     //merging the left part and right part
    }

    public static void merge(int arr[],int si,int ei,int mid){
        int temp[] = new int[ei - si + 1]; // size of left half + right half , left(0,3)- 4,  right(4,6) -3 ,temp size = 7 => 6-0+1 = 7
        int i = si ; //iterator for the left part of the array
        int j = mid+1; // iterator for the right part of the array
        int k = 0; //iterator for the temporary array
        while(i <= mid && j <= ei){    //runs if both conditions are true,1 nd 1,if one part of sorted =>1 nd 0,while loop exists,other part's elements remains leftout
            if(arr[i] < arr[j]){
                temp[k++] = arr[i++];
            }
            else{
                temp[k++] = arr[j++];
            }
        }
        // for leftover elements in left part of array
        while(i <= mid){
            temp[k++] = arr[i++];   
        }
        // for leftover elements in right part of array
        while(j <= ei){
            temp[k++] = arr[j++];
        }
        //copying the temporary array to original array
        for(k = 0,i = si ; k < temp.length ; k++,i++){
            arr[i] = temp[k];
        }
    }

    public static void main(String[] args) {
        int arr[] = {6,3,9,5,2,8};
        mergeSort(arr, 0, arr.length-1);
        printArray(arr);
        
    }
}