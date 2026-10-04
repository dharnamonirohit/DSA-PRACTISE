public class FindNthRoot {
    static int power(int mid , int n , int m){
        int power = 1 ;
        for(int i = 0 ; i < n ; i++){
            power *= mid;
            if(power > m){
                return 2;
            }
        }
        
        if(power == m){
            return 1;
        }
        return 0;
    }
    public static void main(String[] args) {
        int n = 4 , m = 81;
        int low = 1 , high = m;
        int ans = -1;
        while(low <= high){
            int mid = (low+high) / 2;
          
            int val = power(mid,n,m);
            if(val == 1){
                ans = mid;
                break;
            }else if(val == 0){
                low = mid + 1;
            }else{
                high = mid - 1;
            }
        }
        System.out.println(ans);
    }
}
