public class LongestRepeatingCharacterReplacement {
    public  static  int longest(String s , int k){
        int max = 0 , maxval = 0;
        int i = 0 , j = 0;
        int[] count = new int[26];
        while(j < s.length()){
            char ch = s.charAt(j);
            count[ch - 'A'] = count[ch - 'A'] + 1;
            maxval = Math.max(maxval, count[ch - 'A']);

            while((j - i + 1) - maxval > k){
                char c = s.charAt(i);
                count[c - 'A'] = count[c - 'A'] - 1;
                i++;
            }

            max = Math.max(max , j-i+1);
            j++;
        }
        return max;
    }
    public static void main(String[] args) {
        String str = "AABABBA";
        int k = 1;
        System.out.println(longest(str, k));

    }
}
