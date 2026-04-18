


// Program to Calculate Simple Interest and Compound Interest.
import java.util.*;
public class Calculate_SI_and_CI {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Principal Amount: ");
		double Principal_Amount = sc.nextDouble();
		System.out.println("Enter the Rate of interest(in %): ");
		double Rate_of_interest = sc.nextDouble();
		System.out.println("Enter the Time Period (in Years): ");
		double Time_Period = sc.nextDouble();
		
		double Simple_Interest = (Principal_Amount * Rate_of_interest * Time_Period)/100;
		System.out.println("Simple Interest = " + Simple_Interest);


		
		double Amount = Principal_Amount * (Math.pow((1 + Rate_of_interest/100),Time_Period));
		double Compound_Interest = Amount - Principal_Amount;
		System.out.println("Compound Interest = " + Compound_Interest);
		
		sc.close();
		

	}

}
