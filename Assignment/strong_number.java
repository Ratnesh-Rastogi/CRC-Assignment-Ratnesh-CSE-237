
// Program to Check if a number is a Strong number

import java.util.*;

public class strong_number {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        int fact,temp,num,rem,sum;

        System.out.print("Enter the Positive Numbers:- ");
        num = sc.nextInt();

        
            temp = num;
            sum = 0;
            while(temp!=0){
                fact = 1;
                rem = temp % 10;
                while(rem!=0){
                    fact = fact * rem;
                    rem --;
                }
                sum = sum + fact;
                temp = temp/10;
            }
            if(num == sum){
                System.out.print("Strong Number");
            }
            else {
            	System.out.print("Not Strong Number");
            }
        sc.close();

	}

}
