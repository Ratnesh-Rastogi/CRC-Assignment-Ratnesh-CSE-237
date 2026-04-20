

//Program to Generate the Fibonacci sequence up to N terms. 
//                  Ratnesh Rastogi

import java.util.*;

public class FibonacciSeries {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        int N , a = 0 , b = 1, i, c;
        System.out.print("Enter the positive number(must be >0):- ");
        N = sc.nextInt();
        if(N >= 1){
            System.out.print(a + " ");
            if(N>=2){
                System.out.print(b + " ");
            }

            for(i = 3; i <= N; i++){
                c = a + b;
                a = b;
                b = c;
                System.out.print(c + " ");
            }
        }
        else{
            System.out.println("Invalid number");
        }
        sc.close();

	}

}
