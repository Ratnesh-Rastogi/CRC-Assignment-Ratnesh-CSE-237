

// Program to Check if a number is a Strong number 

import java.util.*;

public class Check_Strong_Number {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        int Num,fact,temp,rem,sum;

        System.out.print("Enter the Positive Numbers:- ");
        Num = sc.nextInt();


        temp = Num;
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
            if(Num == sum){
                System.out.print("Strong Number ");
            }
            else {
            	System.out.print("Not Strong Number ");
            }
        sc.close();

	}

}
