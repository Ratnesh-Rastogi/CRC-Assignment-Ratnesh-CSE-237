
// Program to Bit Manipulation: Check if the -th bit is set.
//             Ratnesh Rastogi

import java.util.*;

public class Bitcheck {
	static boolean isKthBitSet(int n, int k) {
        int mask = 1 << k;
        return (n & mask) != 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        System.out.print("Enter bit position (0-based): ");
        int k = sc.nextInt();

        if (isKthBitSet(n, k)) {
            System.out.println("Bit is set");
        } else {
            System.out.println("Bit is not set");
        }

        sc.close();
    }

}
