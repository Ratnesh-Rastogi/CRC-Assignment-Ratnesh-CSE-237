

// Program to Check if a number is a Prime number. 

import java.util.*;

public class Check_Prime {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number:- ");
        int num = sc.nextInt();
        boolean ans = isPrime(num);
        if(ans == true){
            System.out.println("Prime");
        }
        else{
            System.out.println("Not Prime");
        }
        sc.close();

    }

    static boolean isPrime(int num){
        for(int i = 2 ; i * i <= num ; i++){
            if(num % i == 0){
                return false;
            }
        }
        return true;
    }
    

}
