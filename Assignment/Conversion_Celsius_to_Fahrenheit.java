

//Program to Convert temperature from Celsius to Fahrenheit(and vice versa).

public class Conversion_Celsius_to_Fahrenheit {

	public static void main(String[] args) {
		double Celsius = 50;
		Convert_Fahrenheit(Celsius);

		
		double Fahrenheit = 122;
		Convert_Celsius(Fahrenheit);

	}
	
	public static void Convert_Fahrenheit(double Celsius) {
		double Fahrenheit = (int)((Celsius * 9/5)+32);		
		System.out.println("Temperature in Celcius = "+ Celsius +
				" and Fahrenheit = " + Fahrenheit);
	}
	
	public static void Convert_Celsius(double Fahrenheit) {
		double Celsius = ((Fahrenheit-32)*5/9);
		System.out.println("Temperature in Fahrenheit = "+ Fahrenheit+
				" and Celcius = "+ Celsius);
	}
	

}
