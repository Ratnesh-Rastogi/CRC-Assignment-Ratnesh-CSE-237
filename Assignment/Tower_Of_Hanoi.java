
// Program to Solve the Tower of Hanoi problem.
//             Ratnesh Rastogi

import java.util.*;

public class Tower_Of_Hanoi {
	static void hanoi(int n, String from, String to, String aux) {
        if (n == 1) {
            System.out.println("Move disk 1 from " + from + " to " + to);
            return;
        }
        hanoi(n - 1, from, aux, to);
        System.out.println("Move disk " + n + " from " + from + " to " + to);
        hanoi(n - 1, aux, to, from);
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number: ");
        int n = sc.nextInt();
        hanoi(n, "A", "C", "B");
        sc.close();
    }
}
