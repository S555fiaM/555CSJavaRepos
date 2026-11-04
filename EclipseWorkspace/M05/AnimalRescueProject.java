/*
 *  Sophia Marquez
 *  CS1050-003 T/TH
 *  Project Iteration 01(Animal Rescue)     
 *  The program will serve employees at an animal rescue center, to input data of each animal & use the information to calculate each animal's weekly food amount,
determine each animal's weight category, calculate the average daily food amount, identify animals that eat at or above the average daily food amount, & calculate the total amount of food needed for 1 week.
 */

import java.util.Scanner;

//import Scanner Class
public class AnimalRescueProject
{// start of Class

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
		// D,I,A namedAnimals Array w the size of the user inputed # of animals value
		String[] namedAnimals = new String[numAnimals];
		// call namingAnimals Method to store Strings inside each "null" element in
		// []namedAnimals
		namingAnimals(userInput, namedAnimals, numAnimals);
		// D,I,A weights Array w its element size of the user inputed # of animals value
		double[] weights = new double[numAnimals];
		// D,I,A dailyFood Array w its element size of the user inputed # of animals
		// value
		double[] dailyFood = new double[numAnimals];
		// call getAnimalInfo Method for user to enter weight & daily food for each
		// animal
		getAnimalInfo(userInput, namedAnimals, numAnimals, weights, dailyFood);
		// D,I,A wklyFoodAmount[] w its element size of the user inputed # of animals
		// value
		double[] wklyFoodAmount = new double[numAnimals];
		// call calculateWklyFood Method to bring in the value calculated inside Method
		// in each element of wklyFoodAmount Array
		calculateWklyFood(dailyFood, wklyFoodAmount, numAnimals);
		// D,I,A weightCategory[] w its element size of the user inputed # of animals
		// value
		String[] weightCategory = new String[numAnimals];
		// call in animalsWeightCategory Method
		animalsWeightCategory(weights, weightCategory, numAnimals);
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

	/**
	 * @param userInput
	 * @param namedAnimals
	 * @param numAnimals
	 * @param weights
	 * @param dailyFood
	 * @return Method is void, nothing is being returned since any update to the
	 *         []weights & []dailyFood inside the Method will also update that
	 *         memory location on the heap.
	 */
	public static void getAnimalInfo(Scanner currentUserInput3, String[] currentNamedAnimals2, int currentNumAnimals3,
			double[] currentWeights, double[] currentDailyFood)
	{// start of getAnimalInfo Method
		for (int index = 0; index < currentNumAnimals3; index++)
		{// start of for loop
			if (currentWeights[index] == 0 && currentDailyFood[index] == 0)
			{// start of multi-way if, both arrays are inherently 0 so for loop will continue
				System.out.println("Enter the weight in lbs for " + currentNamedAnimals2[index] + ".");
				// prompt user to enter weight for the animal(specific name stored in index will
				// display to user)
				currentWeights[index] = currentUserInput3.nextDouble();
				// user enters the animals weight, is stored in Arrays specific index
				System.out.println("Enter the daily food in cups for " + currentNamedAnimals2[index] + ".");
				// prompt user to enter daily food for animal(specific name stored in index will
				// display to user)
				currentDailyFood[index] = currentUserInput3.nextDouble();
				// user enters the animals daily food, is stored in Arrays specific index
			} // end of if statement
			else if (currentWeights[index] <= 0 && currentDailyFood[index] <= 0)
			{// start of else if, if user inputs a 0 for animals weight or daily food;
				System.out.println("Error, Animals weight & daily food must be greater than 0.");
				// error message will display, for loop will iterate
			} // end of else-if statement
		} // end of for loop
	}// end of getAnimalInfo Method

	/**
	 * @param dailyFood
	 * @param wklyFoodAmount
	 * @param numAnimals
	 * @return Method is void, nothing is being returned since wklyFoodAmount[] is
	 *         an Array.
	 */
	public static void calculateWklyFood(double[] currentDailyFood2, double[] currentWklyFoodAmount,
			int currentNumAnimals4)
	{// start of calculateWklyFood Method
		for (int index = 0; index < currentNumAnimals4; index++)
		{// start of for loop
			currentWklyFoodAmount[index] = currentDailyFood2[index] * 7;
			// wtv value is stored inside each element in dailyFood[] times 7; will be
			// stored in each element inside wklyFoodAmount[] by index
		} // end of for loop
	}// end of calculateWklyFood Method

	public static void animalsWeightCategory(double[] weights, String[] weightCategory, int numAnimals)
	{// start of weightCategory Method
		for (int index = 0; index < numAnimals; index++)
		{// start of for loop
			if (weights[index] < 20)
			{// start of multi-way if/else
				weightCategory[index] = "Small";
			} else if (weights[index] >= 20 && weights[index] < 50)
			{
				weightCategory[index] = "Medium";
			} else if (weights[index] >= 50 && weights[index] < 100)
			{
				weightCategory[index] = "Large";
			} else
			{
				weightCategory[index] = "Extra Large";
			} // end of multi-way if/else
		} // end of for loop

	}// end of weightCategory Method
}// end of Class
