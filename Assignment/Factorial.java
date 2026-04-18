
//Program to Calculate the factorial of a number. 


import java.util.*;
public class Factorial {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a non-negative integer: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
        } else {
            long fact = 1;   // use long to avoid overflow for bigger n

            for (int i = 1; i <= n; i++) {
                fact = fact * i;
            }

            System.out.println(n + "! = " + fact);
        }

        sc.close();
    }
}
