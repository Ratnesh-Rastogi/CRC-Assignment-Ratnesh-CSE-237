
//program to Majority element/ Moore's VoƟng Algorithm.
//              Ratnesh Rastogi


import java.util.*;

public class MajorityElement {
    static int findMajority(int[] arr) {
        int candidate = -1;
        int count = 0;

        
        for (int x : arr) {
            if (count == 0) {
                candidate = x;
                count = 1;
            } else if (x == candidate) {
                count++;
            } else {
                count--;
            }
        }

        count = 0;
        for (int x : arr) {
            if (x == candidate) count++;
        }

        if (count > arr.length / 2) {
            return candidate;
        } else {
            return -1; 
        }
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

        int maj = findMajority(arr);
        if (maj == -1) {
            System.out.println("No majority element");
        } else {
            System.out.println("Majority element: " + maj);
        }

        sc.close();
    }
}
