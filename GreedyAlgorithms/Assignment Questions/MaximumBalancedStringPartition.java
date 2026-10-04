public class MaximumBalancedStringPartition {
    public static int BalancedPartition(String str, int n){
        int count = 0;
        int l = 0 , r = 0;
        for(int i = 0 ; i < n ; i++){
            if(str.charAt(i) == 'L'){
                l++;
            }else{
                r++;
            }

            if(l == r){
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        String str = "LLRRRLLRRL";
        int n = str.length();

        // Function call
        System.out.print(BalancedPartition(str, n) + "\n");
    }
}
