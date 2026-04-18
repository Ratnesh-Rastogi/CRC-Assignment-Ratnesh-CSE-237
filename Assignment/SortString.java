
// Program to Sort a set of strings in alphabetical order
//             Ratnesh Rastogi

import java.util.*;

public class SortString {

	public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
        
        String[] strs = new String[5];
        System.out.println("Enter 5 strings:");
        
        for (int i = 0; i < 5; i++) {
            strs[i] = sc.nextLine();
        }
        
        for (int i = 0; i < 4; i++) {
            for (int j = i + 1; j < 5; j++) {
                if (strs[i].compareTo(strs[j]) > 0) {
                    String temp = strs[i];
                    strs[i] = strs[j];
                    strs[j] = temp;
                }
            }
        }
        
        System.out.println("Sorted:");
        for (String s : strs) {
            System.out.println(s);
        }
        sc.close();

	}

}
