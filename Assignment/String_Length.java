
// Program to Find the length of a string without using strlen
//             Ratnesh Rastogi

import java.util.*;

public class String_Length {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter a string: ");
        String str = sc.nextLine();
        
        int length = 0;

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == '\0') break; 
            length++;
        }
        
        System.out.println("Length of string: " + length);
        sc.close();
    }
}