
// Program to Check if a number is an Armstrong number. 

import java.util.*;


public class Check_Armstorng {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        int temp,num,rem,dc,pow,sum;

        System.out.print("Enter the positive numbers:- ");
        num = sc.nextInt();
        
            temp = num;
            dc = 0;
            while(temp!= 0){
                temp /=10;
                dc++;
            }

            temp = num;
            sum = 0;
            while(temp!=0){
                rem = temp % 10;
                pow = (int)Math.pow(rem,dc);
                sum += pow;
                temp /= 10;
            }
            if(sum == num){
                System.out.print("Armstrong");
            }
            else {
                System.out.print("Not Armstrong");
            }
        sc.close();
	}

}
