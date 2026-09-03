import java.util.Scanner;

public class L06MathCharsString 
{ // beginning of Class
	public static void main(String[] args) 
	{ // beginning of mainMethod
		
		// What is happening for each line?
		double randomDouble = Math.random();
		int randomInt = (int) Math.random();
		randomInt = (int) (Math.random() * 10);
		randomInt = (int) (Math.random() * 10 + 1);
	
		System.out.print("random Double" + randomDouble);
		System.out.print("random Int" + randomInt);
		
		
		
		char middleInitial = 'M';
		int charAsciiValue = (int)'M';
		
		System.out.print("Middle Initial" + middleInitial);
		System.out.print("CharAsciiValue" + charAsciiValue);
		
		String firstName = "Sofia";
				
		System.out.print("First Name" + firstName);
		
		int stringLength = firstName.length();
		char firstInitial = firstName.charAt(0);
		
		char lastLetterPosition = firstName.charAt(stringLength);
		
		Scanner input = new Scanner(System.in);
		String userName = input.next();
	} // end of mainMethod
} // end of Class
