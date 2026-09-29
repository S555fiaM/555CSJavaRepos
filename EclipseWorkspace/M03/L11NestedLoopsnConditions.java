
// import Scanner Class for user input
import java.util.Scanner;

public class L11NestedLoopsnConditions
{ // beginning of Class
	public static void main(String[] args)
	{ // beginning of mainMethod
		// declare String variables
		String username = "meow";
		String password = "w0rd";

		// construct an object identified as userInput.
		Scanner userInput = new Scanner(System.in);

		// prompt for user to enter their username
		System.out.println("Enter your username:");
		String inputtedUserN = userInput.next();
		// prompt for user to enter their password
		System.out.println("Enter your password:");
		String inputtedPassW = userInput.next();

		if (inputtedUserN.equals(username))
		{ // beginning of if inputed username equals the actual username variable
			System.out.println("You entered the username correctly.");

			if (inputtedPassW.equals(password))
			{ // beginning of nested if, if the username is correct & the inputed password
				// equals actual password variable
				System.out.println("You entered the password correctly.");
			} // end of nested if

			else if (inputtedUserN != username)
			{ // beginning of nested else
				System.out.println("You entered the username incorrectly.");
			} // end of nested else

		} // end of if

	} // end of mainMethod
} // end of Class
