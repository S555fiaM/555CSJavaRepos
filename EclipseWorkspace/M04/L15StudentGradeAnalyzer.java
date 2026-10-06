
import java.util.Scanner;

//import Scanner Class
public class L15StudentGradeAnalyzer
{ // beginning of Class
	public static void main(String[] args)
	{ // beginning of mainMethod

		// construct an object identified as userInput.
		Scanner userInput = new Scanner(System.in);
		System.out.println("Enter number of students: ");
		int numStudents = userInput.nextInt();

		// D,I,A array for num of students
		String[] totalStudents = new String[numStudents];

		System.out.println("Enter the names of students: ");
		for (int index = 0; index < numStudents; index++)
		{
			totalStudents[index] = userInput.next();
		}

		userInput.close();
	} // end of mainMethod

} // end of Class
