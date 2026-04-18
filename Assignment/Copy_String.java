
// Program to Copy one string to another without strcpy.
//             Ratnesh Rastogi

import java.util.*;

public class Copy_String {

	public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter source string: ");
        String source = sc.nextLine();
        String destination = new String(new char[source.length()]);

        for (int i = 0; i < source.length(); i++) {
            destination = destination + source.charAt(i);
        }
        
        System.out.println("Source string: " + source);
        System.out.println("Copied string: " + destination);
        
        sc.close();

	}

}
