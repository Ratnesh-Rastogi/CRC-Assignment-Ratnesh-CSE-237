
// Program to  Calculate the sum of digits of a number
//             Ratnesh Rastogi

import java.util.*;


public class sum_of_digits {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num,temp,rem,sum = 0;
		
		System.out.print("Enter the positive integer: ");
		num = sc.nextInt();
		
		temp = num;
		while(temp>0) {
			rem = temp % 10;
			sum = sum + rem;
			temp = temp / 10;
			
		}
		
		System.out.print("Sum of the given number: " + sum);
		
		sc.close();


	}

}
