public class PainterPartition {
    static boolean isValid(int[] arr,int maxTime,int painters){
        int time = 0 , p = 1;
        for(int i : arr){
            if(i > maxTime) return false;
            if(time + i <= maxTime){
                time += i;
            }else{
                p++;
                time = i;
            }
        }
        return p <= painters;
    }


    static int minTime(int[] arr,int painters){
        if(arr.length < painters) return -1;
        int low = Integer.MIN_VALUE , high = 0;
        int ans = 0;
        for(int i : arr){
            low = Math.max(low, i);
            high += i;
        }
        while(low <= high){
            int mid = (low + high)/2;
            if(isValid(arr, mid, painters)){
                ans = mid;
                high = mid - 1;
            }else{
                low = mid + 1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int[] arr = {40,30,10,20};                   // find the minimum time taken by the 2 painters to complete these 4 boards which takes these times repsectively.
        int painters = 2;          //1st painter - 40 , 2nd painter - 30,10,20 , both painters paint at same time , max time overall is 60 which is answer and should be minimum
        System.out.println(minTime(arr,painters));
    }
}
