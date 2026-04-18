
// Program to Bit Manipulation: Toggle the -th bit.
//             Ratnesh Rastogi

import java.util.*;

public class BitToggle {
	static int toggleBit(int n, int k) {
        int mask = 1 << k;
        return n ^ mask;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        System.out.print("Enter bit position to toggle (0-based): ");
        int k = sc.nextInt();

        int result = toggleBit(n, k);

        System.out.println("Result: " + result);

        sc.close();
    }

}
