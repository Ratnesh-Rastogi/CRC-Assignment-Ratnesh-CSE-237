
// Program to Remove all characters in a string except alphabets
//             Ratnesh Rastogi

import java.util.*;

public class Remove_Characters_String {

	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter string: ");
        String str = sc.nextLine();
        
        String result = "";
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z')) {
                result += ch;
            }
        }
        
        System.out.println("Alphabets only: " + result);
        sc.close();

	}

}
