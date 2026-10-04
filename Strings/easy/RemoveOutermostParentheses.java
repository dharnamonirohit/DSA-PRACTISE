public class RemoveOutermostParentheses {
    static String remove(String s) {
        int count = 0;
        StringBuilder ans = new StringBuilder();
        for (char ch : s.toCharArray()) {
            if (ch == '(') {
                if (count > 0) {
                    ans.append(ch);
                }
                count++;
            } else {
                count--;
                if (count > 0) {
                    ans.append(ch);
                }
            }
        }
        return ans.toString();
    }

    public static void main(String[] args) {
        String str = "(()())(())";
        System.out.println(remove(str));

    }
}
