
// Program to Reverse a sentence using Recursion.
//             Ratnesh Rastogi

import java.util.*;


public class ReverseSentence {
    static String rev(String s) {
        if (s.isEmpty()) return s;
        return rev(s.substring(1)) + s.charAt(0);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Sentence: ");
        String s = sc.nextLine();
        System.out.println(rev(s));
        sc.close();
    }
}
