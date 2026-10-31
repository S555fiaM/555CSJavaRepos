
public class AnimalRescueProject
{// start of Class
	public static void main(String[] args)
	{// start of main
		// call programSummary Method to main
		programSummary();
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
	}// end of programSummary Method

}// end of Class
