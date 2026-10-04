public class ReverseWordsInString {
    public static String reverseWords(String s) {
        StringBuilder ans = new StringBuilder();
        String[] words = s.trim().split("\\s+");
        // \\s+
        // \\s means any whitespace character (space, tab, newline).
        // + means one or more.
        // trim() - Removes leading(starting) and trailing(ending) spaces.

        for (int i = words.length - 1; i >= 0; i--) {
            ans.append(words[i]);
            if (i != 0) {
                ans.append(" ");
            }
        }

        return ans.toString();
    }

    public static void main(String[] args) {
        String s = "a good   example";
        String[] words = s.split(" ");
        // actual array is ["a", "good", "", "", "example"] because there are multiple
        // consecutive spaces.

        System.out.println("ok");
        for (String word : words) {
            System.out.print(word + " ");
        }
        System.out.println();
        System.out.println(reverseWords(s));

    }
}
