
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
		char userSectionCap = Character.toUpperCase(userSection);

		// use switch statement to test if userSection is valid or invalid.
		switch (userSectionCap)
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
		// declare int variable to store the user inputed row.
		int userRow = userInput.nextInt();

		// D,I,A variable to store ticketPrice for multi-way if-else statement.
		int ticketPrice = 0;

		if (userRow >= 1 && userRow <= 15)
		{ // beginning of if
			ticketPrice = 450;
		} // end of if
		else if (userRow >= 16 && userRow <= 30)
		{ // beginning of 1st condition else/if
			ticketPrice = 300;

		} // end of else/if
		else if (userRow >= 31 && userRow <= 60)
		{ // beginning of 2nd condition else/if
			ticketPrice = 200;
		} // end of else/if
		else
		{ // beginning of else
			System.out.println("You entered an invalid row section, Program ending.");
		} // end of else

		// display the users concert ticket using stored variables.
		System.out.println("Your ticket is: " + userSectionCap + ", Row #" + userRow + ", $" + ticketPrice);

		// close Scanner class
		userInput.close();

	} // end of mainMethod
} // end of Class
