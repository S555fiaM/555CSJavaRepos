
/*
 *  Name: Sophia Marquez
 *  Class: CS1050-003 T/TH
 *  Description: Guided Exploration 03
 *  Program uses a Method that retrieves the 
 *  user inputed exponent to be raised to the user inputed base.
 *  Using another Method that does the calculation of base^exponent.
 */
import java.util.Scanner;

//import Scanner Class
public class L10ValidateNum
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
		// close Scanner
		userInput.close();
	} // end of mainMethod

	// Method getExponent will use the user inputed variable to perform the Method &
	// return an int variable
	public static int getExponent(Scanner userInput)
	{ // beginning of GetExponent Method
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
	} // end of getExponent Method

	// Method calculateBaseToExp will use the exponent & base variables in main to
	// perform calculation.
	// will return a double variable
	public static double calculateBaseToExp(double base, int exponent)
	{ // beginning of calculateBaseToExp Method
		// D,I,A to 1 for the multiplication statement
		double result = 1.0;

		// initialize loop with control variable count against exponent
		for (int count = 1; count <= exponent; count++)
		{
			// each time the loop iterates: base & result will be * & added to result
			// variable
			result = result * base;
		}
		// returns result variable to mainMethod
		return result;
	} // end of calculateBaseToExp Method
} // end of Class
