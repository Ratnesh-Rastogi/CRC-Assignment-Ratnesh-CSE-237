
// Program to Add two matrices.
//             Ratnesh Rastogi

import java.util.*;

public class Add_to_Matrices {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows and columns : ");
        int r = sc.nextInt();
        int c = sc.nextInt();
        
        int[][] mat1 = new int[r][c];
        int[][] mat2 = new int[r][c];
        
        System.out.println("Enter matrix 1:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                mat1[i][j] = sc.nextInt();
            }
        }
        
        System.out.println("Enter matrix 2:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                mat2[i][j] = sc.nextInt();
            }
        }
        
        int[][] sum = new int[r][c];
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                sum[i][j] = mat1[i][j] + mat2[i][j];
            }
        }
        
        System.out.println("Sum matrix:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                System.out.print(sum[i][j] + " ");
            }
            System.out.println();
        }
        
        sc.close();

	}

}
