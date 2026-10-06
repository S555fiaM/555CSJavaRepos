
//import Scanner Class
import java.util.Scanner;

public class L10ValidateNum
{ // beginning of Class
	public static void main(String[] args)
	{ // beginning of mainMethod

		// construct an object identified as userInput.
		Scanner userInput = new Scanner(System.in);
		// initialize exponent variable
		int exponent;
		// do this statement
		do
		{
			// prompt user to enter a positive num
			System.out.println("Enter a positive number: ");
			// user inputs value for exponent
			exponent = userInput.nextInt();
			// if user inputs a value less than or equal to 0
			if (exponent <= 0)
			{
				// this error message will display
				System.out.println("Error. Enter a number greater than 0.");
			}
			// so the loop will iterate since condition is true
			// but while this condition becomes false
		} while (exponent <= 0);
		// this message will display
		System.out.println("The exponent is " + exponent + ".");

		// prompt user to enter base
		System.out.println("Enter a base: ");
		double base = userInput.nextDouble();

		double result = 1;

		// initialize loop with control variable c against exponent
		for (int c = 1; c <= exponent; c++)
		{
			// each time the loop iterates: base & result will be * & added to result
			// variable
			result = result * base;
		}
		// display results of base^exponent
		System.out.println("The " + base + " raised to the power of " + exponent + " is " + result + ".");

	} // end of mainMethod

} // end of Class
