
//program to  String Compression .
//              Ratnesh Rastogi



import java.util.*;

public class StringCompression {
    static String compress(String s) {
        if (s == null || s.isEmpty()) return s;

        StringBuilder ans = new StringBuilder();
        int count = 1;

        for (int i = 1; i <= s.length(); i++) {
            if (i < s.length() && s.charAt(i) == s.charAt(i - 1)) {
                count++;
            } else {
                ans.append(s.charAt(i - 1));
                ans.append(count);
                count = 1;
            }
        }
        return ans.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string: ");
        String s = sc.nextLine();

        String compressed = compress(s);
        System.out.println("Compressed string: " + compressed);

        sc.close();
    }
}