
// Program to  Find the sum and average of array elements.
//             Ratnesh Rastogi

import java.util.*;

public class Sum_and_Average_of_Array {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += arr[i];
        }
        
        double average = (double) sum / n;
        System.out.println("Sum: " + sum);
        System.out.println("Average: "+ average);
        
        sc.close();

	}

}
