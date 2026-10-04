public class MinimizeMaxDistanceToGasStation {

    static boolean canPLace(int[] stations , int k , double dist){
        int st = 0;
        for(int i = 1 ; i < stations.length ; i++){
            double gap = stations[i] - stations[i-1];
            st += (int)(gap/dist);
            if(gap == dist * (int)(gap/dist)){
                st--;
            }
            if(st > k){
                return false;
            }
        }
        return true;
    }

    static double minimumDistance(int[] stations , int k){
        double low = 0;
        double high = 0;
        for(int i = 1 ; i < stations.length ; i ++){
            high = Math.max(high,stations[i] - stations[i-1]);
        }
        while(high - low > 1e-6){
            double mid = (low+high) / 2.0;
            if(canPLace(stations, k, mid)){
                high = mid;
            }else{
                low = mid;
            }
        }
        return high;
    }
    public static void main(String[] args) {
        int[] arr = {1,13,17,23};
        int k = 5;
        System.out.println(minimumDistance(arr, k));
    }
}
