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

		while (num < maxInt)
		{
			++num;
		}
		num--;
		while (nextNum < num)
		{
			++nextNum;
		}
		nextNum--;
		while (minNum < nextNum)
		{
			++minNum;
		}
		minNum--;

		int sumResult = calculatingSum(maxInt, num, nextNum, minNum);
		System.out.println(" The sum of the numbers before your " + maxInt + " & including it is: " + sumResult);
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
		int sum = 0;
		int randNum = 1;
		while (sum <= sumResult)
			sum = sum + randNum;
		randNum++;

		return sumResult;
	} // end of calculatingSum Method
} // end of Class
