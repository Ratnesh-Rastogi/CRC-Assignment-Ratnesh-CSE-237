
// Program to Check if a matrix is symmetric
//             Ratnesh Rastogi

import java.util.*;

public class Check_Symmetric_Matrix {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter matrix size (n x n): ");
        int n = sc.nextInt();
        
        int[][] mat = new int[n][n];
        System.out.println("Enter matrix elements row by row:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                mat[i][j] = sc.nextInt();
            }
        }
        
        boolean isSymmetric = true;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (mat[i][j] != mat[j][i]) {
                    isSymmetric = false;
                    break;
                }
            }
            if (!isSymmetric) break;
        }
        
        if (isSymmetric) {
            System.out.println("Matrix is symmetric");
        } else {
            System.out.println("Matrix is not symmetric");
        }
        
        sc.close();
	}

}
