
// Program to Find the Transpose of a matrix.
//             Ratnesh Rastogi

import java.util.*;

public class Transpose_of_matrix {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows and columns : ");
        int r = sc.nextInt();
        int c = sc.nextInt();
        
        int[][] mat = new int[r][c];
        System.out.println("Enter matrix elements:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                mat[i][j] = sc.nextInt();
            }
        }
        
        int[][] transpose = new int[c][r];
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                transpose[j][i] = mat[i][j];
            }
        }
        
        System.out.println("Transpose matrix:");
        for (int i = 0; i < c; i++) {
            for (int j = 0; j < r; j++) {
                System.out.print(transpose[i][j] + " ");
            }
            System.out.println();
        }
        
        sc.close();

	}

}
