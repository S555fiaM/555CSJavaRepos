
// import utility package to use Scanner Class.
import java.util.Scanner;

public class GE02MadLib
{ // beginning of Class
	public static void main(String[] args)
	{ // beginning of mainMethod

		// declare String variables
		String firstName;
		String lastName;
		String noun;
		String verb;
		String adjective;
		String place;

		// construct an object identified as userInput
		Scanner userInput = new Scanner(System.in);

		// prompt user to enter their first name.
		System.out.println("Enter your first name: ");
		firstName = userInput.next();
		// prompt user to enter their last name.
		System.out.println("Enter your last name: ");
		lastName = userInput.next();
		// prompt user to enter a noun.
		System.out.println("Enter a noun: ");
		noun = userInput.next();
		// prompt user to enter a verb.
		System.out.println("Enter a verb ending with ing: ");
		verb = userInput.next();
		// prompt user to enter an adjective.
		System.out.println("Enter a adjective: ");
		adjective = userInput.next();
		// prompt user to enter a place.
		System.out.println("Enter a place: ");
		place = userInput.next();

		// print the story using the user inputed String variables.
		System.out.println(
				"Once upon a time, " + firstName + " " + lastName + " was eager to experience a " + noun + ".");
		System.out.println("Everybody was " + verb + " during the " + adjective + " " + place + ".");
		System.out.println(firstName + " favorite letter is " + favLetter + ".");
		char favLetter = firstName.charAt(0);

	} // end of mainMethod

} // end of Class
