import java.util.Scanner;

public class L15AnalyzeNumbers
{
	public static void main(String[] args)
	{
		Scanner userInput = new Scanner(System.in);
		System.out.print("Enter the number of items: ");
		int numberItems = userInput.nextInt();

		double[] numbers = new double[numberItems];
		System.out.println("Value of numbers variable: " + numbers);
		double sum = 0;

		System.out.print("Enter the numbers: ");
		for (int i = 0; i < numberItems; i++)
		{
			numbers[i] = userInput.nextDouble();
			sum += numbers[i];
		}

		double average = sum / numberItems;

		int count = 0; // The number of elements above average
		for (int i = 0; i < numberItems; i++)
		{
			if (numbers[i] > average)
			{
				count++;
				System.out.println("Average is " + average);
				System.out.println("Number of elements above the average is " + count);
			}
		}
		userInput.close();
	}

}
