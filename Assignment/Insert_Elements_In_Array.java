
// Program to   Insert an element at a specific position in an array
//             Ratnesh Rastogi

import java.util.*;

public class Insert_Elements_In_Array {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n + 1];
        
        System.out.println("Enter original array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        
        System.out.print("Enter element to insert: ");
        int element = sc.nextInt();
        System.out.print("Enter position : ");
        int pos = sc.nextInt();
        
        for (int i = n; i > pos; i--) {
            arr[i] = arr[i - 1];
        }
        arr[pos] = element;
        
        System.out.print("New array: ");
        for (int i = 0; i <= n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        
        sc.close();

	}

}
