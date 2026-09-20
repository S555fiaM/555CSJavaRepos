
//import Scanner package
import java.util.Scanner;

public class CharsnStringsL06
{ // beginning of Class
	public static void main(String[] args)
	{ // beginning of mainMethod

		Scanner input = new Scanner(System.in);
		System.out.println("Enter first name");
		String firstName = input.next();
		System.out.println("First name is " + firstName);
		System.out.println("\nEnter the initial of your last name");
		char lastInitial = input.next().charAt(0);
		String summary = "Hello " + firstName + " " + lastInitial + ".";
		System.out.println(summary);
		input.close();

	} // end of mainMethod
} // end of Class
