import java.util.Arrays;

public class AnagramChecker {

    public static boolean areAnagrams(String str1, String str2) {
        // 1. Handle null or empty strings
        if (str1 == null || str2 == null) {
            return false; // Or handle as per specific requirements
        }

        // 2. Convert to lowercase and remove whitespace (for case-insensitive and
        // space-agnostic check)
        str1 = str1.toLowerCase().replace(" ", "");
        str2 = str2.toLowerCase().replace(" ", "");

        // 3. Check if lengths are equal
        if (str1.length() != str2.length()) {
            return false;
        }

        // 4. Convert to character arrays and sort
        char[] charArray1 = str1.toCharArray();
        char[] charArray2 = str2.toCharArray();

        Arrays.sort(charArray1);
        Arrays.sort(charArray2);

        // 5. Compare sorted arrays
        return Arrays.equals(charArray1, charArray2);
    }

    public static void main(String[] args) {
        String s1 = "Listen";
        String s2 = "Silent";
        String s3 = "Hello";
        String s4 = "World";

        System.out.println("'" + s1 + "' and '" + s2 + "' are anagrams: " + areAnagrams(s1, s2)); // true
        System.out.println("'" + s3 + "' and '" + s4 + "' are anagrams: " + areAnagrams(s3, s4)); // false
    }
}
