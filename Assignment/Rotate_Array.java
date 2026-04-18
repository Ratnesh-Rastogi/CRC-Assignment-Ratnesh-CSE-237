
// Program to Rotate an array left or right by N positions
//             Ratnesh Rastogi

import java.util.*;

public class Rotate_Array {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        
        System.out.print("Left(1) or Right(2)? ");
        int dir = sc.nextInt();
        System.out.print("Enter positions: ");
        int k = sc.nextInt() % n;
        
        System.out.print("Original: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        
        int[] temp = new int[k];
        if (dir == 1) {
            for (int i = 0; i < k; i++) {
                temp[i] = arr[i];
            }
            for (int i = 0; i < n - k; i++) {
                arr[i] = arr[i + k];
            }
            for (int i = 0; i < k; i++) {
                arr[n - k + i] = temp[i];
            }
        } else {
            for (int i = 0; i < k; i++) {
                temp[i] = arr[n - k + i];
            }
            for (int i = n - 1; i >= k; i--) {
                arr[i] = arr[i - k];
            }
            for (int i = 0; i < k; i++) {
                arr[i] = temp[i];
            }
        }
        
        System.out.print("Rotated: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        
        sc.close();

	}

}
