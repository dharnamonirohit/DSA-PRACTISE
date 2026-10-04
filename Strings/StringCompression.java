public class StringCompression {
    //USING STRING BUILDER 
    public static String compres(String str) {
        if (str == null || str.length() == 0)
            return str;

        StringBuilder newStr = new StringBuilder();
        int i = 0;

        while (i < str.length()) {
            char currentChar = str.charAt(i);
            int count = 1;

            // Count consecutive identical characters
            while (i + 1 < str.length() && str.charAt(i + 1) == currentChar) {
                count++;
                i++;
            }

            newStr.append(currentChar);
            newStr.append(count);
            i++; // Move to the next character
        }

        return newStr.toString();
    }


    public static String compress(String str) {
        String newStr = "";
        // Example: aaabc

        for (int i = 0; i < str.length(); i++) {
            int count = 1;

            while (i < str.length() - 1 && str.charAt(i) == str.charAt(i + 1)) {
                count++;
                i++;
            }

            newStr += str.charAt(i);
            if (count > 1) {
                newStr += count;
            }
        }

        return newStr;
    }


    public static void main(String[] args) {
        String str = "aaabbcccdd";
        System.out.println(compress(str));

    }
}
