import java.util.Scanner;

//import Scanner Class
/**
 * Name: Sophia Marquez Class: CS1050-003 T/TH Description: Guided Exploration
 * 03 Program will collect user inputed animal information in order to calculate
 * each animals weekly food amount & place each animal into a size category by
 * their weight.
 */
public class GE03AnimalRescue
{ // beginning of Class
	public static void main(String[] args)
	{ // beginning of main

		// construct an object identified as userInput.
		Scanner userInput = new Scanner(System.in);

		// prompt user to enter number of animals at the rescue
		System.out.println("Enter number of animals at the rescue:\n");
		int numberOfAnimals = userInput.nextInt();

		// initialize outer loop var to 1 to control the while loop
		int animalIndexNum = 1;

		while (animalIndexNum <= numberOfAnimals)
		{// beginning outer while loop

			// prompt user to enter data for 1st animal & will iterate until (boolean
			// expression) becomes false.
			System.out.println("Enter data for animal " + animalIndexNum + ":");
			// prompt user to enter name to be stored as String
			System.out.println("Enter animal name with no spaces:");
			String animalName = userInput.next();

			// D,I,A weight var to initialize the 1st while loop
			double weight = 0;
			// declare outside nested while loop in order to use variable inside the outer
			// while loop
			// 2nd nested while loop.
			String category = "";

			// while weight is 0
			while (weight == 0)
			{ // beginning of 1st nested while loop
				// this statement will print so user can input weight
				System.out.print("Enter its weight in lbs: ");
				weight = userInput.nextDouble();

				// if user inputs a weight that is less than or equal to 0
				if (weight <= 0)
				{ // beginning of if
					// this will prompt user to reenter the weight again
					System.out.println("Error: Weight must be greater than 0.");
				} // end of if
					// call in animalWeightCategory Method before 1st nested while loop ends
				category = animalWeightCategory(weight);
				// display weight category of specific animal at index
				System.out.println("The weight category for animal " + animalIndexNum + ": " + category);
			} // end of 1st nested while loop

			// D,I,A foodAmount var to initialize the 2nd while loop
			double foodAmount = 0;
			// while foodAmount is 0

			while (foodAmount == 0)
			{ // beginning of 2nd nested while loop
				// this statement will print so user can input food amount
				System.out.print("Enter its daily food amount in cups: ");
				foodAmount = userInput.nextDouble();
				// if user inputs food amount to be less than or equal to 0
				if (foodAmount <= 0)
				{ // beginning of if
					// this will prompt user to reenter the food amount again
					System.out.println("Error: Food amount must be greater than 0.");
				} // end of if

			} // end of 2nd nested while loop
				// call in calculateWeeklyFoodAmount Method inside outer while loop to display
				// to the console
			double result = calculateWeeklyFoodAmount(foodAmount);
			System.out.println("The Weekly food amount for animal " + animalIndexNum + ": " + result + " cups\n");
			// call in collectSummaryData Method in order to display summary of animal
			// before the outer loop iterates to the next animal
			String summary = collectSummaryData(animalName, weight, category, foodAmount, result);
			System.out.println(summary);
			// will iterate to the next animal depending on number of animals user inputed
			animalIndexNum++;
		} // end of outer while loop

		// close Scanner
		userInput.close();

	} // end of main

	/**
	 * @param foodAmount
	 * @return It will return a double data type since a double foodAmount var is a
	 *         bigger data type than the int daysInWeek var.(Implicitly casts)
	 */// Method will calculate an animals daily food amount by 7.
		// Its parameters are the user inputed foodAmount var in main since its going to
		// use it into the new Method.
	public static double calculateWeeklyFoodAmount(double foodAmount)
	{ // beginning of Method
		// var for calculation
		int daysInWeek = 7;
		double weeklyFoodAm = foodAmount * daysInWeek;
		double result = weeklyFoodAm;
		// shorten variable identifier so its simpler
		return result;
	} // end of Method

	/**
	 * @param weight
	 * @return It will return a String data type from the multi-way if-else
	 *         statement
	 */// Method will categorize the user inputed weight variable into the statement
		// inside the (rational op boolean expressions)
	public static String animalWeightCategory(double weight)
	{ // beginning of animalWeightCatgory Method
		if (weight < 20)
		{
			String smallCategory = "Small";
		} else if (weight >= 20 && weight < 50)
		{
			String medCategory = ("Medium");
		} else if (weight >= 50 && weight < 100)
		{
			String largeCategory = ("Large");
		} else
		{
			String xLargeCategory = ("Extra Large");
		}
		return ("");
	}// end of animalWeightCatgory Method

	/**
	 * @param animalName
	 * @param weight
	 * @param category
	 * @param foodAmount
	 * @param result
	 * @return It will return a String data type storing the summary of each animal.
	 *         Method will use user inputed variables & Method calculated variables
	 *         in order to create a summary that is a string for each animal.
	 */
	public static String collectSummaryData(String animalName, double weight, String category, double foodAmount,
			double result)
	{// beginning of collectSummaryData Method
		return "Animal Name: " + animalName + "\n" + "Weight: " + weight + " lbs\n" + "Weight Category: " + category
				+ "\n" + "Daily Food Amount: " + foodAmount + " cups\n" + "Weekly Food Amount: " + result + " cups\n";
	}// end of collectSummaryData Method

	public static void programSummary()
	{
		// display summary of what the program will do to console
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

	}

}// end of Class
