
// Program to  Find the GCD of two numbers using Recursion
//             Ratnesh Rastogi

import java.util.*;

public class GCD_Recursion {
	static int gcd(int a, int b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number: ");
        int a = sc.nextInt();
        System.out.print("Enter the Number: ");
        int b = sc.nextInt();
        System.out.println(gcd(a, b));
        sc.close();
    }
}
