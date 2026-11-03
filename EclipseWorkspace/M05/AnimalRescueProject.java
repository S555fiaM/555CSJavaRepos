
/*
 *  Name: Sophia Marquez
 *  Class: CS1050-003 T/TH
 *  Description: Project Iteration 01(Animal Rescue)     
 *  The program will serve employees at an animal rescue center, to input data of each animal & use the information to calculate each animal's weekly food amount,
determine each animal's weight category, calculate the average daily food amount, identify animals that eat at or above the average daily food amount, & calculate the total amount of food needed for 1 week.
 */
import java.util.Scanner;

//import Scanner Class
public class AnimalRescueProject
{// start of Class
	/**
	 * @param args
	 */
	public static void main(String[] args)
	{// start of main
		// call programSummary Method to main
		programSummary();
		// construct an object identified as userInput
		Scanner userInput = new Scanner(System.in);
		// declare int variable to store inputed # of animals
		int numAnimals = 0;
		// call validAnimals Method to change/validate the # inside numAnimals currently
		// stored in main
		numAnimals = validAnimals(userInput, numAnimals);
		// D,I,A namedAnimals array w the size of the user inputed # of animals value
		String[] namedAnimals = new String[numAnimals];
		// call namingAnimals Method to store Strings inside each "null" element in
		// []namedAnimals
		namingAnimals(userInput, namedAnimals, numAnimals);
		// D,I,A weights array w its element size of the user inputed # of animals value
		Double[] weights = new Double[numAnimals];
		// D,I,A dailyFood array w its element size of the user inputed # of animals
		// value
		Double[] dailyFood = new Double[numAnimals];
		getAnimalInfo(userInput, namedAnimals, numAnimals, weights, dailyFood);
	}// end of main

	/**
	 * Methods purpose is to display the summary of the programs overview.
	 * 
	 * @param no variables passed into Methods parameter since it is returning
	 *           nothing(void)
	 * @return Method is void, not returning anything
	 **/
	public static void programSummary()
	{// display summary of what the program will do to console
		System.out.println("**************************************");
		System.out.println("Animal Rescue Center Analysis");
		System.out.println("**************************************\n");
		System.out.println("A rescue employee enters the number of animals currently in the rescue.\n");
		System.out.println("For each animal, the employee enters:\n");
		System.out.println("Their name");
		System.out.println("Their weight in lbs");
		System.out.println("Their daily food amount in cups\n");
		System.out.println("The program analyzes the animal information to:");
		System.out.println("Calculate each animal's weekly food amount.");
		System.out.println("Categorize each animal by weight.\n");
		System.out.println("Small: less than 20 lbs");
		System.out.println("Medium: 20 to less than 50 lbs");
		System.out.println("Large: 50 to less than 100 lbs");
		System.out.println("Extra Large: 100 lbs or greater\n");
		System.out.println("Calculate the total amount of food needed for all animals for one week.\n");
		System.out.println("Calculate the average daily food amount for all animals.\n");
		System.out.println("Identify animals that eat at or above the average daily food amount.\n");
	}// end of programSummary Method

	/**
	 * Methods purpose is to validate the # of animals inputed by user is greater
	 * than 0, return it to main & have it stored there.
	 * 
	 * @param currentUserInput
	 * @param currentNumAnimals
	 * @return Method will return an int value inputed by user, which will be stored
	 *         in numAnimals in main
	 */
	public static int validAnimals(Scanner currentUserInput, int currentNumAnimals)
	{// start of validAnimals Method
		while (currentNumAnimals == 0)
		{// start of while loop
			System.out.println("Enter number of animals at the rescue:");
			// remove "int" since Java thinks you are re-declaring when you are re-assigning
			// assign currentNumAnimals to wtv user inputs
			currentNumAnimals = currentUserInput.nextInt();
			if (currentNumAnimals <= 0)
			{// start of if # of animals is less than 0 statement
				System.out.println("Error, Number of animals must be greater than 0.");
			} // end of one-way if statement
		} // end of while loop

		return currentNumAnimals;
		// return value stored in currentNumAnimals back to main.
	}// end of validAnimals Method

	/**
	 * Methods purpose is to store a String(animals name) inside each empty/"null"
	 * element in the []namedAnimals
	 * 
	 * @param currentUserInput2
	 * @param currentNamedAnimals
	 * @param currentNumAnimals2
	 * @return Method is void, nothing is being returned since any update to the
	 *         []namedAnimals inside the Method will also update that memory
	 *         location on the heap.
	 */
	public static void namingAnimals(Scanner currentUserInput2, String[] currentNamedAnimals, int currentNumAnimals2)
	{// start of namingAnimals Method
		for (int index = 0; index < currentNumAnimals2; index++)
		{// start of for loop
			System.out.println("Enter the names of each animal at the rescue:");
			// prompt user to enter the names of each animal
			currentNamedAnimals[index] = currentUserInput2.next();
			// user inputs a String for every element of []namedAnimals during each
			// iteration
		} // end of for loop
	}// end of namingAnimals Method

	public static void getAnimalInfo(Scanner userInput, String[] namedAnimals, int numAnimals, Double[] weights,
			Double[] dailyFood)
	{// start of getAnimalInfo Method
		for (int index = 0; index < numAnimals; index++)
		{// start of for loop
			if (weights[index] == 0 && dailyFood[index] == 0)
			{
				System.out.println("Enter the weight in lbs for " + namedAnimals + ".");
				weights[index] = userInput.nextDouble();
				System.out.println("Enter the daily food in cups for " + namedAnimals + ".");
				dailyFood[index] = userInput.nextDouble();
			} // end of if statement
			else if (weights[index] <= 0 && dailyFood[index] <= 0)
			{
				System.out.println("Error, Animals weight & daily food must be greater than 0.");
			} // end of else-if statement
		} // end of for loop
	}// end of getAnimalInfo Method
}// end of Class
