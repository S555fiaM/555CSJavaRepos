import java.util.Scanner;

public class AnimalRescueProject
{// start of Class
	public static void main(String[] args)
	{// start of main
		// call programSummary Method to main
		programSummary();
		// construct an object identified as userInput.
		Scanner userInput = new Scanner(System.in);
		// declare int variable to store inputed # of animals
		int numAnimals = 0;
		numAnimals = validAnimals(userInput, numAnimals);
	}// end of main

	/**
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

	public static int validAnimals(Scanner currentUserInput, int currentNumAnimals)
	{// start of validAnimals Method
		while (currentNumAnimals == 0)
		{// start of while loop
			System.out.println("Enter number of animals at the rescue:");
			// remove int since Java thinks you are re-declaring when you are re-assigning
			currentNumAnimals = currentUserInput.nextInt();
			if (currentNumAnimals <= 0)
			{// start of if # of animals is less than 0 statement
				System.out.println("Error, Number of animals must be greater than 0.");
			} // end of one-way if statement
		} // end of while loop

		return currentNumAnimals;
	}// end of validAnimals Method

}// end of Class
