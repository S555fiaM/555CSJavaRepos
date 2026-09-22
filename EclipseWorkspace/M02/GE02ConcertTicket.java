
// import Scanner class for user input
import java.util.Scanner;

public class GE02ConcertTicket
{ // beginning of Class
	public static void main(String[] args)
	{ // beginning of mainMethod

		// D,I,A char variables
		char frontSection = 'F';
		char centerSection = 'C';
		char sideSection = 'S';
		char upperSection = 'U';

		// construct an object identified as userInput.
		Scanner userInput = new Scanner(System.in);

		// prompt user to enter a section char.
		System.out.println("Enter your desired section.\n" + frontSection + ": Front\n" + centerSection + ": Center\n"
				+ sideSection + ": Side\n" + upperSection + ": Upper");

		// declare char variable to store the user input.
		char userSection = userInput.next().charAt(0);
		// use Character Class method to convert the char inputed to upper-case if they
		// didn't capitalize it.

		// use switch statement to test if userSection is valid or invalid.
		switch (userSection)
		{ // beginning of switch
		case 'F':
			System.out.println("You entered F: for Front Section.");
			break;
		case 'C':
			System.out.println("You entered C: for Center Section.");
			break;
		case 'S':
			System.out.println("You entered S: for Side Section.");
			break;
		case 'U':
			System.out.println("You entered U: for Upper Section.");
			break;
		default:
			System.out.println("You entered an invalid section.");
		} // end of switch

		// prompt user to enter a row #
		System.out.println("\nEnter your desired row number.\n" + "1-15: $450\n" + "16-30: $300\n" + "31-60: $200");
		int userRow = userInput.nextInt();

		int ticketPrice = 0;

		if (userRow >= 1 && userRow <= 15)
		{
			ticketPrice = 450;
		} else if (userRow >= 16 && userRow <= 30)
		{
			ticketPrice = 300;

		} else if (userRow >= 31 && userRow <= 60)
		{
			ticketPrice = 200;
		} else
		{
			System.out.println("You entered an invalid row section, Program ending.");
		}

		System.out.println("Your ticket is: " + userSection + ", Row #" + userRow + ", $" + ticketPrice);

	} // end of mainMethod
} // end of Class
