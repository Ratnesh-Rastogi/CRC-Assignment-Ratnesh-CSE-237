//program to  Find the first and last Position " / Kaden's Algo 
//              Ratnesh Rastogi

import java.util.*;

public class FirstLastPosition {
    static int[] findFirstLast(int[] arr, int target) {
        int first = -1;
        int last = -1;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                if (first == -1) {
                    first = i;
                }
                last = i;
            }
        }

        return new int[]{first, last};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter target element: ");
        int target = sc.nextInt();

        int[] res = findFirstLast(arr, target);

        System.out.println("First position: " + res[0]);
        System.out.println("Last position: " + res[1]);

        sc.close();
    }
}