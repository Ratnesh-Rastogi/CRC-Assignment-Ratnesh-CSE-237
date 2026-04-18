


//Program to Check if a number is even or odd (using bitwise operators).

public class Check_Even_Odd_with_Bitwise {

	public static void main(String[] args) {
		int num = 27;
		
		if((num | 1) > num) {
			System.out.println("Even Number");
		}
		else {
			System.out.println("Odd Number");

		}

	}

}
