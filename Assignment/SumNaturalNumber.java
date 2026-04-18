
// Program to Find the sum of natural numbers using Recursion
//             Ratnesh Rastogi

import java.util.*;

public class SumNaturalNumber {
	static int sum(int n) {
        if (n <= 0) return 0;
        return n + sum(n - 1);
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int n = sc.nextInt();
        System.out.println(sum(n));
        sc.close();
    }
}
