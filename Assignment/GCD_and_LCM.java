
// Program to Find the GCD (HCF) and LCM of two numbers.
//             Ratnesh Rastogi

import java.util.*;

public class GCD_and_LCM {

		public static int gcd(int a, int b) {
			if(b == 0) {
				return a;
			}
			return gcd(b ,a % b);
		}
		
		public static int lcm(int a , int b) {
			return Math.abs(a * b) / gcd(a ,b);
		}
		
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter first number: ");
	        int num1 = sc.nextInt();
	        System.out.print("Enter second number: ");
	        int num2 = sc.nextInt();

	        int GCD = gcd(num1, num2);
	        int LCM = lcm(num1, num2);

	        System.out.println("GCD (HCF): " + GCD);
	        System.out.println("LCM: " + LCM);

	        sc.close();

	}

}
