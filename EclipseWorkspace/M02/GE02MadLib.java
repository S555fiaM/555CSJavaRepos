
// import utility package to use Scanner Class.
import java.util.Scanner;

public class GE02MadLib
{ // beginning of Class
	public static void main(String[] args)
	{ // beginning of mainMethod

		// declare String variables capitalizing the "S" since the word String is a
		// Class.
		String firstName;
		String lastName;
		String noun;
		String verb;
		String adjective;
		String place;

		// construct an object identified as userInput.
		Scanner userInput = new Scanner(System.in);

		// prompt user to enter their first name.
		System.out.println("Enter your first name: ");
		// userInput.next() is object & Method that will read in what the user types
		// from the keyboard & store it in the declared String firstName.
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
		// store the first letter of the name inputed in the String variable firstName
		// as a char identified as favLetter.
		// the Method .charAt(0) returns the character at the first position of what is
		// stored in the String firstName.
		char favLetter = firstName.charAt(0);

		// print a story concatenating(joining together) all the user inputed String &
		// char variables.
		System.out.println("Once upon a time, " + firstName + " " + lastName + " was eager to experience a " + noun
				+ ". " + "Everybody was " + verb + " during the " + adjective + " " + place + ". " + firstName
				+ "'s favorite letter is " + favLetter + ".");

		// close Scanner Class
		userInput.close();
	} // end of mainMethod
} // end of Class
