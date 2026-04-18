

// Program to Swap two numbers without a temporary variable.


public class Sapping_without_temp_variable {

	public static void main(String[] args) {
		int a = 21;
		int b = 7;
		System.out.println("Before Swapping: ");
		System.out.println("a = "+a);
		System.out.println("b = "+b);
		
		a = a + b;
		b = a - b;
		a = a - b;
		System.out.println("After Swapping: ");
		System.out.println("a = "+a);
		System.out.println("b = "+b);

	}

}
