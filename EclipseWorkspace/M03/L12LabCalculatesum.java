import java.util.Scanner;

//import Scanner Class
public class L12LabCalculatesum
{ // beginning of Class
	public static void main(String[] args)
	{ // beginning of mainMethod
		// prompt user to enter the max int for loop
		System.out.println("Enter a maximum integer:");
		// construct an object identified as userInput.
		Scanner userInput = new Scanner(System.in);
		// maxInt variable will store the user inputed int
		int maxInt = userInput.nextInt();
		int num = 0;
		int nextNum = 0;
		int minNum = 0;
		// all 4 ^ are loop control variables

		while (num < maxInt)
		// loop will repeat until (condition) is false
		{
			++num;
			// num will increment to 4, where after the loop will close
		}
		num--;
		// outside the 1st loop, num will decrement to 3
		while (nextNum < num)
		// loop will repeat until (condition) is false
		{
			++nextNum;
			// nextNum will increment to 3, where after the loop will close
		}
		nextNum--;
		// outside the 2nd loop, nextNum will decrement to 2
		while (minNum < nextNum)
		// loop will repeat until (condition) is false
		{
			++minNum;
			// minNum will increment to 2, where after the loop will close
		}
		minNum--;
		// outside the 3rd loop, minNum will decrement to 1

		int sumResult = calculatingSum(maxInt, num, nextNum, minNum);
		// the sumResult stored in the calculatingSum Method is returned inside to the
		// mainMethod.
		System.out.println(" The sum of the numbers before your " + maxInt + " & including it is: " + sumResult);
		// display the sum of all the variables including the user inputed max int to
		// the console.
		userInput.close();
		// closes Scanner Class
	} // end of mainMethod

	/**
	 * @param maxInt
	 * @param num
	 * @param nextNum
	 * @param minNum
	 * @return a int variable named sumResult storing the sum of all 4 int variables
	 *         inside the (parameters).
	 */
	public static int calculatingSum(int maxInt, int num, int nextNum, int minNum)
	{ // beginning of calculatingSum Method

		int sumResult = (maxInt + num + nextNum + minNum);
		return sumResult;
		// will return the value stored in sumResult back to the mainMethod.
	} // end of calculatingSum Method
} // end of Class
