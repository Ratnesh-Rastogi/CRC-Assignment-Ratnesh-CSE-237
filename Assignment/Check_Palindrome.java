

//Program to Check if a number is a Palindrome (e.g., 121).

import java.util.*;

public class Check_Palindrome {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
        int temp,num ,rem,rev;

        System.out.print("Enter the positive numbers:- ");
        num = input.nextInt();
        if(num<=0){
            System.out.print("Enter only Positive numbers");
        }
        else{
                temp = num;
                rev = 0;
                while(temp!=0){
                    rem = temp % 10;
                    rev = (rev * 10) + rem;
                    temp /= 10;
                }
                if(rev == num){
                    System.out.print("Palindrome");
                }
                else {
                	System.out.print("Not Palindrome");
                }
        }
        input.close();

	}

}
