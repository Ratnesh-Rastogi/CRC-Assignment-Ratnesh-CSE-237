
// Program to Multiply two matrices
//             Ratnesh Rastogi

import java.util.*;

public class Multiplication_of_Matrices {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        System.out.print("Matrix 1 rows, cols: ");
        int r1 = sc.nextInt();
        int c1 = sc.nextInt();
        
        System.out.print("Matrix 2 rows, cols: ");
        int r2 = sc.nextInt();
        int c2 = sc.nextInt();
        
        if (c1 != r2) {
            System.out.println("Invalid dimensions!");
        } else {
            int[][] mat1 = new int[r1][c1];
            int[][] mat2 = new int[r2][c2];
            
            System.out.println("Enter matrix 1:");
            for (int i = 0; i < r1; i++) {
                for (int j = 0; j < c1; j++) {
                    mat1[i][j] = sc.nextInt();
                }
            }
            
            System.out.println("Enter matrix 2:");
            for (int i = 0; i < r2; i++) {
                for (int j = 0; j < c2; j++) {
                    mat2[i][j] = sc.nextInt();
                }
            }
            
            int[][] result = new int[r1][c2];
            for (int i = 0; i < r1; i++) {
                for (int j = 0; j < c2; j++) {
                    for (int k = 0; k < c1; k++) {
                        result[i][j] += mat1[i][k] * mat2[k][j];
                    }
                }
            }
            
            System.out.println("Result matrix:");
            for (int i = 0; i < r1; i++) {
                for (int j = 0; j < c2; j++) {
                    System.out.print(result[i][j] + " ");
                }
                System.out.println();
            }
        }
        sc.close();

	}

}
