/*
 * Name: Sophia Marquez
 * Class: CS1050 T/TH
 * Description: Animal Rescue Center Analysis - Iteration 02
 */
public class AnimalRescue02
{// start of public Class
	public static void main(String[] args)
	{// start of main
		// call programOverview Method in main
		programOverview();

		// finalize test Animal Class
		Animals animal1 = new Animals("Freya", "Cat", 18.00, 1.90);
		animal1.displayAnimalAnalysis("Sofia's Rescue", 6, 1);
	}// end of main

	/**
	 * Methods purpose is to display the programs overview.
	 * 
	 * @param 0 variables passed into Methods parameter since it's void
	 * @return Method is void, not returning anything
	 **/
	public static void programOverview()
	{
		System.out.println("**************************************");
		System.out.println("Animal Rescue Center Analysis");
		System.out.println("**************************************");
		System.out.println("Reads animal information from a text file");
		System.out.println("Calculates average daily & total weekly food");
		System.out.println("Displays each animal's weight category & weekly food");
		System.out.println("Writes rescue information and analysis to a file\n");
	}
}// end of public Class

class Animals
{// start of Animals Class
//declare instance variables(attributes) of an Animal
	private String name;
	private String species;
	private double weight;
	private double dailyFoodAmount;

	Animals(String name, String species, double weight, double dailyFoodAmount)
	{// constructor for instance variables
		this.name = name;
		this.species = species;
		this.weight = weight;
		this.dailyFoodAmount = dailyFoodAmount;
	}// end of constructor

	String getName()
	{// Method for accessing(getter) the String name
		return name;
	}

	String getSpecies()
	{// Method for accessing(getter) the String species
		return species;
	}

	double getWeight()
	{// Method for accessing(getter) the double weight
		return weight;
	}

	double getDailyFoodAmount()
	{// Method for accessing(getter) the double dailyFoodAmount
		return dailyFoodAmount;
	}

	/**
	 * @param
	 * @return double wklyFoodAmount Methods purpose is to calculate each animals
	 *         weekly food amount using the dailyFoodAmount instance var
	 */
	public double calculateWklyFood()
	{// start of Method
		double wklyFoodAmount = dailyFoodAmount * 7;
		return wklyFoodAmount;
	}// end of calculateWklyFood Method

	/**
	 * @param
	 * @return String weightCategory Methods purpose is to categorize an animals
	 *         weight into a category
	 */
	public String weightCategory()
	{// start of Method
		String weightCategory;
		// declare String weightCategory for multi-way if/else

		if (weight < 20)
		{
			weightCategory = "Small";
		} else if (weight >= 20 && weight < 50)
		{
			weightCategory = "Medium";
		} else if (weight >= 50 && weight < 100)
		{
			weightCategory = "Large";
		} else
		{
			weightCategory = "Extra Large";
		}

		return weightCategory;
	}// end of weightCategory Method

	/**
	 * @param rescueName1, maxNumAnimals1, animalCount1
	 * @return Method is void, only purpose is to display data to the console
	 */
	public void displayAnimalAnalysis(String rescueName1, int maxNumAnimals1, int animalCount1)
	{// start of Method
		System.out.println("========== " + rescueName1 + " summary ==========");
		System.out.println("Max number of animals that the rescue holds: " + maxNumAnimals1);
		System.out.println("Current number of animals at the rescue: " + animalCount1 + "\n");
		System.out.println("Name: " + name);
		System.out.println("Species: " + species);
		System.out.println("Weight: " + weight);
		System.out.println("Weight category: " + weightCategory());
		System.out.println("Daily food amount: " + dailyFoodAmount);
		System.out.println("Weekly food amount: " + calculateWklyFood());
		System.out.println("\n**************************************\n");
	}// end of displayAnimalAnalysis Method
}// end of Animals Class

class RescueCenter
{// start of RescueCenter Class
//declare instance variables(attributes) of a RescueCenter
	private String rescueName;
	private Animals animal[];
	private int animalCount;
	private int maxNumAnimals;

	RescueCenter(String rescueName, int animalCount, int maxNumAnimals)
	{// constructor for instance variables
		this.rescueName = rescueName;
		this.animalCount = animalCount;
		animalCount = 0;
		this.maxNumAnimals = maxNumAnimals;
		animal = new Animals[maxNumAnimals];
	}

	String getRescueName()
	{// Method for accessing(getter) the String rescueName
		return rescueName;
	}

	int getAnimalCount()
	{// Method for accessing(getter) the int animalCount
		return animalCount;
	}

	/**
	 * @param animal1
	 * @param animalCount1 Method will store an object in animal Array by the
	 *                     incrementing of animalCount value index
	 */
	public void addAnimal(Animals animal1)
	{
		if (animalCount < animal.length)
		{// if the value in animalCount is less than the element length of animal Object
			// Array
			animal[animalCount] = animal1;
			animalCount++;
			// will increase the animalCount by 1 each iteration, & store an object in
			// animal Array dependent on the index value of animalCount
		} // end of if
		else
		{// animalCount can't be greater than animal array length
			System.out.println(rescueName + " is full. Can't add another animal.");
		} // so this will display to console
	}// end of addAnimal Method

	public void displayAnimalResults()
	{

	}

	public double calculateTotalWklyFood()
	{
		return 0.0;
	}

	public double calculateAvgDailyFood()
	{
		return 0.0;
	}

	public void displayAnimalsAtOrAboveAvgDF()
	{

	}

	public void writeAnimalsToFile()
	{

	}

}// end of RescueCenter Class
