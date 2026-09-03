/**
 * This program takes user input to see if they can guess the 
 * random number generated. Add comments to explain the code.
 */

import java.util.Scanner;

public class GuessNumber
{ // beginning of Class
	public static void main(String[] args)
	{	// beginning of mainMethod	
		final int RANDOM_MULTIPLIER = 100;
		// constant declared, initialized & assigned to value 100
		int number = (int) (Math.random() * RANDOM_MULTIPLIER) + 1;

		Scanner keyboardInput = new Scanner(System.in);
		// Scanner class is stated & an object is created, assigned to reference variable named keyboardInput
		System.out.println("Guess a magic number between 0 and 100");

		int guess = -1;
		while (guess != number)
		{

			System.out.print("\nEnter your guess: ");
			guess = keyboardInput.nextInt();

			if (guess == number) 
			{
				System.out.println("Yes, the number is " + number);
			}
			else if (guess > number)
			{
				System.out.println("Your guess is too high");
			}
			else
			{
				System.out.println("Your guess is too low");
			}
		}

	}//end of mainMethod
}//end of class
