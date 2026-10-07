
import java.util.Scanner;

//import Scanner Class
public class L15StudentGradeAnalyzer
{ // beginning of Class
	public static void main(String[] args)
	{ // beginning of mainMethod

		// construct an object identified as userInput.
		Scanner userInput = new Scanner(System.in);
		// prompt user to enter number of students
		System.out.println("Enter number of students: ");
		int numStudents = userInput.nextInt();

		// D,I,A totalStudent array w the size of the user inputed value
		String[] totalStudents = new String[numStudents];

		// prompt user to enter the names of the students
		System.out.println("Enter the names of students: ");
		// initial for loop with index variable at 0,
		// will be tested against numSTudents variable, each iteration the index will
		// increase
		for (int index = 0; index < numStudents; index++)
		{ // beginning of for
			// each iteration of index of the array, user will input the name of each
			// student
			totalStudents[index] = userInput.next();
		} // end of for

		// create an array to store final grades of each student
		double[] finalGrades = new userInput.nextDouble();

		userInput.close();
	} // end of mainMethod

} // end of Class
