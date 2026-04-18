
// Program to Create a function to check for Prime/Armstrong/Perfect numbers.
//             Ratnesh Rastogi

import java.util.*;

public class Check_Prime_Armstrong_Perfect_Numbers {
	
	public static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
    
    public static boolean isArmstrong(int n) {
        int original = n, sum = 0, digits = 0;
        while (original != 0) {
            original /= 10;
            digits++;
        }
        original = n;
        while (original != 0) {
            int digit = original % 10;
            sum += (int)Math.pow(digit, digits);
            original /= 10;
        }
        return sum == n;
    }
    
    public static boolean isPerfect(int n) {
        int sum = 1;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                sum += i;
                if (i != n / i) sum += n / i;
            }
        }
        return sum == n;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int num = sc.nextInt();
        
        System.out.println("Prime: " + isPrime(num));
        System.out.println("Armstrong: " + isArmstrong(num));
        System.out.println("Perfect: " + isPerfect(num));
        
        sc.close();
    }

}
