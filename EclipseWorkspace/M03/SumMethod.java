
/*
 *  Name: Sophia Marquez
 *  Class: CS1050-003 T/TH
 *  Description: Guided Exploration 03
 *  Program uses a Method that calculates the sum of all the numbers that come
 *  before the max number, as well including the max number itself.
 */
import java.util.Scanner;

//import Scanner Class
public class SumMethod
{ // beginning of Class
	public static void main(String[] args)
	{ // beginning of mainMethod

		// construct an object identified as userInput.
		Scanner userInput = new Scanner(System.in);
		// prompt user to enter the max int for loop
		System.out.println("Enter a maximum integer:");
		// maxInt variable will store the user inputed int
		int maxInt = userInput.nextInt();
		// calls in sumMethod to mainMethod
		int totalSum = sum(maxInt);
		// display the sum of numbers
		System.out.println("Sum of numbers from 1 to " + maxInt + " is " + totalSum);

		// close Scanner
		userInput.close();
	} // end of mainMethod

	// sum Method will calculate the sum of all numbers that come before the inputed
	// max(including it)
	// returns an int result
	public static int sum(int maxInt)
	{ // beginning of sumMethod

		// D,I,A result variable
		int totalSum = 0;
		// D,I,A variable that will test the while(condition)
		int loopCounter = 1;

		// loop will iterate while loopCounter is less than or equal to the users
		// inputed value
		while (loopCounter <= maxInt)
		{ // beginning of while
			// each iteration the result will be added onto by itself & the loopCounter
			totalSum = totalSum + loopCounter;
			// keeps the loop iterating until the while (condition) becomes false
			loopCounter++;
		} // end of while
			// returns result back to mainMethod
		return totalSum;

	} // end of sumMethod

} // end of Class
