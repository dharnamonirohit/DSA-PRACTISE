public class schooltrip {
    public static int minimum(int n , int x , int k){
        int ans = 0;
        if(x % k == 0) return 0;
        if(x > k) return x % k;
        if(x < k){
            int num = k-x;
            if((num + x) % k == 0){
                if(num > x){
                    return x;
                }else{
                    return num;
                }
            }
        }
        return 0;
    }
    public static void main(String[] args) {
        System.out.println(minimum(5, 4, 2));
        System.out.println(minimum(5, 5, 3));
        System.out.println(minimum(5, 1, 3));
        System.out.println(minimum(5, 2, 3));
    }
}
