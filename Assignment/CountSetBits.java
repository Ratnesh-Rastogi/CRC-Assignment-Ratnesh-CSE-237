
// Program to Count set bits in an integer.
//             Ratnesh Rastogi

import java.util.*;

public class CountSetBits {
	static int countBits(int n) {
        int count = 0;
        while (n > 0) {
            count += (n & 1);  
            n >>= 1;           
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        int result = countBits(n);
        System.out.println("Number of set bits: " + result);

        sc.close();
    }

}
