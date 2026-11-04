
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
		// call in displayDataSummary Method
		displayDataSummary(numAnimals, namedAnimals, weights, weightCategory, dailyFood, wklyFoodAmount);
		// D,I,A double variable to store value during each iteration of the
		// calculateAllAnimalsWklyFood Method
		double sum = 0;
		// D,I,A double variable to store all animals weekly food
		double allWklyFood = 0;
		// bring back the variable allWklyFood that was returned by
		// calculateAllAnimalsWklyFood Method
		allWklyFood = calculateAllAnimalsWklyFood(numAnimals, wklyFoodAmount, sum, allWklyFood);
		// D,I,A doble variable to store value during each iteration of the avgDailyFood
		// Method
		double sumDF = 0;
		// D,I,A double variable to store the value of the average daily food for all
		// animals
		double avgDF = 0;
		// bring back variable avgDf that was returned by calculateAvgDailyFood Method
		avgDF = calculateAvgDailyFood(numAnimals, dailyFood, sumDF, avgDF);
		// call in displayRescueAnalysisSummary Method
		displayRescueAnalysisSummary(numAnimals, allWklyFood);
		// call in displayAnimalsAboveAvg Method
		displayAnimalsAboveAvg(numAnimals, dailyFood, avgDF, namedAnimals);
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
	 * @param userInput
	 * @param numAnimals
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
	 * @param userInput
	 * @param namedAnimals
	 * @param numAnimals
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
	 * Methods purpose is to store user inputed values for each element inside
	 * weights[] & dailyFood[] since before Method, the values on the heap are 0
	 * 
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
	 * Methods purpose is to calculate all animals weekly food amount & change all
	 * default values in wklyFoodAmount[] to the Methods calculated values
	 * 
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

	/**
	 * Methods purpose is to assign all animals to a size category according to
	 * their weight, changing the default value "null" inside weightCategory[] to a
	 * String from the multi-way if/else
	 * 
	 * @param weights
	 * @param weightCategory
	 * @param numAnimals
	 * @return Method is void, nothing is being returned since weightCategory[] is
	 *         an Array
	 */
	public static void animalsWeightCategory(double[] currentWeights2, String[] currentWeightCategory,
			int currentNumAnimals5)
	{// start of weightCategory Method
		for (int index = 0; index < currentNumAnimals5; index++)
		{// start of for loop
			if (currentWeights2[index] < 20)
			{// start of multi-way if/else
				currentWeightCategory[index] = "Small";
			} else if (currentWeights2[index] >= 20 && currentWeights2[index] < 50)
			{
				currentWeightCategory[index] = "Medium";
			} else if (currentWeights2[index] >= 50 && currentWeights2[index] < 100)
			{
				currentWeightCategory[index] = "Large";
			} else
			{
				currentWeightCategory[index] = "Extra Large";
			} // end of multi-way if/else
		} // end of for loop
	}// end of weightCategory Method

	/**
	 * Methods purpose is to display each animals data summary by the for loop, &
	 * the index incrementing in each Array.
	 * 
	 * @param numAnimals
	 * @param namedAnimals
	 * @param weights
	 * @param weightCategory
	 * @param dailyFood
	 * @param wklyFoodAmount
	 * @return Method is void, nothing is being returned.
	 */
	public static void displayDataSummary(int currentNumAnimals6, String[] currentNamedAnimals3,
			double[] currentWeights3, String[] currentWeightCategory2, double[] currentDailyFood3,
			double[] currentWklyFoodAmount2)
	{// start of displayDataSummaryMethod
		for (int index = 0; index < currentNumAnimals6; index++)
		{// start of for loop, where each index of animal will display by increment
			System.out.println("Animal name: " + currentNamedAnimals3[index] + "\n" + "Weight: "
					+ currentWeights3[index] + " lbs\n" + "Weight Category: " + currentWeightCategory2[index] + "\n"
					+ "Daily food amount: " + currentDailyFood3[index] + " cups\n" + "Weekly food amount: "
					+ currentWklyFoodAmount2[index] + " cups\n");
		} // end of for loop
	}// end of displayDataSummary Method

	/**
	 * Methods purpose is to calculate the weekly food amount of ALL animals, the
	 * variable that eventually stores all of the values inside the wklyFoodAmount[]
	 * heap will be returned to main.
	 * 
	 * @param numAnimals
	 * @param wklyFoodAmount
	 * @param sum
	 * @param allWklyFood
	 * @return Method is returning a double variable back to main
	 */
	public static double calculateAllAnimalsWklyFood(int currentNumAnimals7, double[] currentWklyFoodAmount3,
			double currentSum, double currentAllWklyFood)
	{// start of calculateAllAnimalsWklyFood Method
		for (int index = 0; index < currentNumAnimals7; index++)
		{// start of for loop
			currentSum += currentWklyFoodAmount3[index];
			// during each incrementation, the value inside wklyFoodAmount[] will be added
			// to sum variable
			currentAllWklyFood = currentSum;
			// after incrementation, the value inside sum will be assigned to allWklyFood
			// variable
		} // end of for loop
		return currentAllWklyFood;
		// return variable to main
	}// end of calculateAllAnimalsWklyFood Method

	/**
	 * Methods purpose is to calculate the value of average daily food of All
	 * animals, the variable that will store the average daily food value will be
	 * returned back to main.
	 * 
	 * @param numAnimals
	 * @param dailyFood
	 * @param sumDF
	 * @param avgDF
	 * @return Method is returning a double variable back to main
	 */
	/**
	 * @param currentNumAnimals8
	 * @param currentDailyFood4
	 * @param currentSumDF
	 * @param currentAvgDF
	 * @return
	 */
	/**
	 * @param currentNumAnimals8
	 * @param currentDailyFood4
	 * @param currentSumDF
	 * @param currentAvgDF
	 * @return
	 */
	public static double calculateAvgDailyFood(int currentNumAnimals8, double[] currentDailyFood4, double currentSumDF,
			double currentAvgDF)
	{// start of calculateAvgDailyFood Method
		for (int index = 0; index < currentNumAnimals8; index++)
		{// start of for loop
			currentSumDF += currentDailyFood4[index];
			// during each incrementation, the value inside dailyFood[] will be added to the
			// sumDF variable
			currentAvgDF = currentSumDF / currentDailyFood4.length;
			// the value inside sumDf will be divided by the element length of dailyFood[] &
			// assigned to the avgDF variable
		} // end of for loop
		return currentAvgDF;
		// return variable to main
	}// end of calculateAvgDailyFood Method

	/**
	 * Methods purpose is to display 2 pieces of information for the rescue
	 * analysis.
	 * 
	 * @param numAnimals
	 * @param allWklyFood
	 * @return Method is void, nothing is being returned to main solely displaying
	 *         info
	 */
	public static void displayRescueAnalysisSummary(int currentNumAnimals9, double currentAllWklyFood2)
	{// start of displayRescueAnalysisSummary Method
		System.out.println("========== Rescue Analysis Summary ==========\n" + "Number of Animals: "
				+ currentNumAnimals9 + "\n" + "Total Weekly Food Required: " + currentAllWklyFood2 + " cups\n");
	}// end of displayRescueAnalysisSummary Method

	/**
	 * Methods purpose is to display the avg daily food amount, & what animals are
	 * at or above avg with their daily food amounts.
	 * 
	 * @param numAnimals
	 * @param dailyFood
	 * @param avgDF
	 * @param namedAnimals
	 * @return Method is void, not returning anything but solely displaying info
	 */
	public static void displayAnimalsAboveAvg(int currentNumAnimals10, double[] currentDailyFood5, double currentAvgDF2,
			String[] currentNamedAnimals4)
	{// start of displayAnimalsAboveAvg Method
		System.out.println("Average daily food amount: " + currentAvgDF2 + " cups\n");
		System.out.println("Animals At or Above Average Daily Food Amount: ");
		for (int index = 0; index < currentNumAnimals10; index++)
		{// start of for loop
			if (currentDailyFood5[index] > currentAvgDF2)
			{// start of one-way if statement
				System.out.println(currentNamedAnimals4[index] + ": " + currentDailyFood5[index] + " cups");
				// display animals name & their daily food amount if they are at or above avg
			} // end of if
		} // end of for loop
	}// end of displayAnimalsAboveAvg Method

}// end of Class
