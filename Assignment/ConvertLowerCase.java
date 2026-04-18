
// Program to Convert a string to lowercase/uppercase.
//             Ratnesh Rastogi

import java.util.*;

public class ConvertLowerCase {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the String: ");
        String str = sc.nextLine();
        
        String lower = "";
        String upper = "";
        
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch >= 'A' && ch <= 'Z') {
                lower += (char)(ch + 32);
                upper += ch;
            } else if (ch >= 'a' && ch <= 'z') {
                lower += ch;
                upper += (char)(ch - 32);
            } else {
                lower += ch;
                upper += ch;
            }
        }
        
        System.out.println("Lowercase: " + lower);
        System.out.println("Uppercase: " + upper);
        sc.close();

	}

}
