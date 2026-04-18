
//Program to Check if a character is a vowel or consonant. 

import java.util.*;

public class VowelConsonant {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);

        char lower = Character.toLowerCase(ch);

        if (Character.isLetter(ch)) {
            if (lower == 'a' || lower == 'e' || lower == 'i'
                    || lower == 'o' || lower == 'u') {
                System.out.println(ch + " is a vowel.");
            } else {
                System.out.println(ch + " is a consonant.");
            }
        } else {
            System.out.println("Invalid input ");
        }

        sc.close();
    }
}
