
// Program to Compare two strings without strcmp.
//             Ratnesh Rastogi

import java.util.*;

public class CompareString {

	public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter first string: ");
        String str1 = sc.nextLine();
        
        System.out.print("Enter second string: ");
        String str2 = sc.nextLine();
        
        boolean equal = true;
        int minLen = Math.min(str1.length(), str2.length());
        
        for (int i = 0; i < minLen; i++) {
            if (str1.charAt(i) != str2.charAt(i)) {
                equal = false;
                break;
            }
        }
        
        if (equal && str1.length() == str2.length()) {
            System.out.println("Strings are equal");
        } else {
            System.out.println("Strings are not equal");
        }
        
        sc.close();

	}

}
