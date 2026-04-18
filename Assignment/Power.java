
// Program to Calculate the power of a number using Recursion.
//             Ratnesh Rastogi

import java.util.*;

public class Power {
	static int power(int base, int exp) {
        if (exp == 0) return 1;
        return base * power(base, exp - 1);
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the base: ");
        int base = sc.nextInt();
        System.out.print("Enter the exp: ");
        int exp = sc.nextInt();
        System.out.println(power(base, exp));
        sc.close();
    }
}
