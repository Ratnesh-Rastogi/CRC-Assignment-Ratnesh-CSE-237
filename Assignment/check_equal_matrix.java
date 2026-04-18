
// Program to Check if two matrices are equal. 
//             Ratnesh Rastogi

import java.util.*;

public class check_equal_matrix {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter rows and cols: ");
        int rows = sc.nextInt();
        int cols = sc.nextInt();

        int[][] a = new int[rows][cols];
        int[][] b = new int[rows][cols];

        System.out.println("Enter elements of first matrix:");
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                a[i][j] = sc.nextInt();

        System.out.println("Enter elements of second matrix:");
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                b[i][j] = sc.nextInt();

        boolean equal = true;

        for (int i = 0; i < rows && equal; i++)
            for (int j = 0; j < cols; j++)
                if (a[i][j] != b[i][j]) {
                    equal = false;
                    break;
                }

        if (equal)
            System.out.println("Matrices are equal");
        else
            System.out.println("Matrices are not equal");

        sc.close();

	}

}
