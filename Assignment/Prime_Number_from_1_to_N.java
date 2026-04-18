
// Program to Print all Prime numbers between 1 and N

import java.util.*;

public class Prime_Number_from_1_to_N {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        int N,num = 2,i;

        System.out.print("Enter the positive number:- ");
        N = sc.nextInt();
        if(N == 1 ){
            System.out.print("1 is not a Prime number");
        }
        else if(N < 1){
            System.out.println("Enter only positive number");
        }
        else{
            System.out.print("Prime Numbers are:- ");
            while(num <= N){
                boolean isPrime = true;
                for(i = 2; i < num; i++){
                    if(num % i == 0){
                        isPrime = false;
                        break;
                    }
                }
                if(isPrime){
                    System.out.print(num + " ");
                }
                num++;

            }
        }
        sc.close();

	}

}
