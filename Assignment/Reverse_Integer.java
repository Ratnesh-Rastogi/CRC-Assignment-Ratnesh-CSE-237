
// Program to Reverse a given integer
//             Ratnesh Rastogi

import java.util.*;

public class Reverse_Integer {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num,temp,rem,rev = 0;
		
		System.out.print("Enter the positive integer: ");
		num = sc.nextInt();
		
		temp = num;
		while(temp>0) {
			rem = temp % 10;
			rev = rev*10 + rem;
			temp = temp / 10;
		}
		
		System.out.print("Reverse of the given number: " + rev);
		
		sc.close();

	}

}
