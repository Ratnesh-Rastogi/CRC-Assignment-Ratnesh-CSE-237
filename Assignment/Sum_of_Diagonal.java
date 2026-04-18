
// Program to Calculate the sum of diagonal elements.
//             Ratnesh Rastogi

import java.util.*;

public class Sum_of_Diagonal {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter rows and cols: ");
        int rows = sc.nextInt();
        int cols = sc.nextInt();

        int[][] a = new int[rows][cols];

        System.out.println("Enter elements of matrix:");
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                a[i][j] = sc.nextInt();

        int limit = Math.min(rows, cols);   
        int mainSum = 0;

        for (int i = 0; i < limit; i++)
            mainSum += a[i][i];            

        System.out.println("Sum of diagonal elements = " + mainSum);

        sc.close();

	}

}
