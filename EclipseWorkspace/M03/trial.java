
//import Scanner Class
import java.util.Scanner;

public class trial
{ // beginning of Class

	public static void main(String[] args)
	{ // beginning of mainMethod

		// construct an object identified as userInput.
		Scanner userInput = new Scanner(System.in);

		// call in getExponent Method
		int exponent = getExponent(userInput);

		// prompt user to enter a base num stored as a double
		System.out.println("Enter the base: ");
		double base = userInput.nextDouble();

		// call in Method that calculate base^exponent
		double result = calculateBaseToExp(base, exponent);

		// display results of userInput variables & Method
		System.out.println("The " + base + " raised to the power of " + exponent + " is " + result + ".");
	}

	// Method getExponent will use the user inputed variable to perform the Method &
	// return an int variable
	public static int getExponent(Scanner userInput)
	{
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
			// until the while loop condition becomes false
		} while (exponent <= 0);
		// then this message will display
		System.out.println("The exponent is " + exponent + ".");
		// this statement returns exponent variable to the mainMethod
		return exponent;
	}

	public static double calculateBaseToExp(double base, int exponent)
	{
		double result = 1;

		for (int i = 1; i <= exponent; i++)
		{
			result = result * base;
		}

		return result;
	}
}