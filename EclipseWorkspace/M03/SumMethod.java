
/*
 *  Name: Sophia Marquez
 *  Class: CS1050-003 T/TH
 *  Description: Guided Exploration 01 
 *  
 */
import java.util.Scanner;

/**
 * 
 */
/**
 * 
 */
public class SumMethod
{
	public static void main(String[] args)
	{
		// construct an object identified as userInput.
		Scanner userInput = new Scanner(System.in);
		// prompt user to enter the max int for loop
		System.out.println("Enter a maximum integer:");
		// maxInt variable will store the user inputed int
		int maxInt = userInput.nextInt();

		int totalSum = sum(maxInt);
		System.out.println("Sum of numbers from 1 to " + maxInt + " is " + totalSum);

		userInput.close();
	}

	public static int sum(int maxInt)
	{ // beginning of sumMethod
		int totalSum = 0;
		int loopCounter = 1;

		while (loopCounter <= maxInt)
		{
			totalSum = totalSum + loopCounter;
			loopCounter++;
		}
		return totalSum;

	} // end of sumMethod

} // end of Class
