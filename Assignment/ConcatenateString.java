
// Program to Concatenate two strings without strcat
//             Ratnesh Rastogi

import java.util.*;

public class ConcatenateString {

	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter first string: ");
        String str1 = sc.nextLine();
        
        System.out.print("Enter second string: ");
        String str2 = sc.nextLine();
        
        StringBuilder result = new StringBuilder();
        
        for (int i = 0; i < str1.length(); i++) {
            result.append(str1.charAt(i));
        }
        
        for (int i = 0; i < str2.length(); i++) {
            result.append(str2.charAt(i));
        }
        
        System.out.println("Concatenated string: " + result.toString());
        sc.close();

	}

}
