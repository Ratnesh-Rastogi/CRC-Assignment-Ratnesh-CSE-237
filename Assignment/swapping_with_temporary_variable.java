
// Program to Swap two numbers using a temporary variable.



public class swapping_with_temporary_variable {

	public static void main(String[] args) {
		int a = 15;
		int b = 30;
		System.out.println("Before Swapping: ");
		System.out.println("a = "+a);
		System.out.println("b = "+b);
		int temp = a;
		a = b;
		b = temp;
		System.out.println("After Swapping: ");
		System.out.println("a = "+a);
		System.out.println("b = "+b);

	}

}
