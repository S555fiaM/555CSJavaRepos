
//import Scanner Class
import java.util.Scanner;

public class L10LoopsPractice
{ // beginning of Class
	public static void main(String[] args)
	{ // beginning of mainMethod

		// D,I,A variable num1 & num2
		int num1 = (int) (Math.random() * 10);
		int num2 = (int) (Math.random() * 10);

		// construct an object identified as userInput.
		Scanner userInput = new Scanner(System.in);

		// prompt user to guess sum of variable num1 & num2
		System.out.print("What is " + num1 + " + " + num2 + "? ");
		// store user input answer in int variable
		int answer = userInput.nextInt();

		// loop when while the users answer is NOT what num1+num2 is
		while (num1 + num2 != answer)
		{
			// this statement will keep repeating
			System.out.print("Wrong answer. Try again." + " What is " + num1 + " + " + num2 + "? ");
			answer = userInput.nextInt();
		}
		// until they answer correctly then this statement will display
		System.out.println("You got it!");

		// 2ND WHILE LOOP EX

		// prompt user to enter a number to be stored in numStudent
		System.out.println("Enter number of students in class:");
		int numStudent = userInput.nextInt();
		// set studentCount var to 1 for the while loop
		int studentCount = 1;

		// while studentCount "1" is less than or equal to wtv is
		// stored in numStudent, the loop will repeat
		while (studentCount <= numStudent)
		{
			// each time the loop repeats(iterates) this print
			// statement will run & afterwards studentCount var
			// is going to increment by 1 each iteration until
			// it surpasses wtv is stored in numStudents.
			// then the loop will close since the while
			// condition will become false.
			System.out.println("Processing student" + studentCount);
			studentCount++;
		}

		// DO WHILE EX
		// declare int variable data w no value in memory yet
		int data;
		// D,I,A int variable sum to 0
		int sum = 0;

		// do the statements inside while data variable is NOT 0
		do
		{
			// prompt user to enter an int for the uninitialized
			// data variable
			System.out.print("Enter an integer (the input ends if it is 0): ");
			data = userInput.nextInt();
			// wtv is inside of data variable will be added into
			// sum as the loop iterates
			sum += data;
			// this loop will iterate while data is NOT 0
		} while (data != 0);

		// FOR LOOP EX

		for (int i = 0; i <= 3; i++)
		{
			System.out.println("This is iteration " + i + " of the " + "for-loop");
		}

		// close Scanner Class
		userInput.close();

	} // end of mainMethod
} // end of Class
