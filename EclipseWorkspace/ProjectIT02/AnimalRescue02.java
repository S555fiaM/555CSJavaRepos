/*
 * Name: Sophia Marquez
 * Class: CS1050 T/TH
 * Description: Animal Rescue Center Analysis - Iteration 02
 */
/**
 * 
 */
public class AnimalRescue02
{// start of public Class
	public static void main(String[] args)
	{// start of main
		// call programOverview Method in main
		programOverview();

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

	public double calculateWklyFood()
	{

	}

	public String weightCategory()
	{

	}

	public void displayAnimalAnalysis()
	{

	}
}// end of Animals Class

class RescueCenter
{// start of RescueCenter Class
//declare instance variables(attributes) of a RescueCenter
	private String rescueName;
	private Animals animal[];
	private int animalCount;

	RescueCenter(String rescueName, int animalCount)
	{// constructor for instance variables
		this.rescueName = rescueName;
		this.animalCount = animalCount;
		animal = new Animals[animalCount];
	}

	String getRescueName()
	{// Method for accessing(getter) the String rescueName
		return rescueName;
	}

	int getAnimalCount()
	{// Method for accessing(getter) the int animalCount
		return animalCount;
	}

	public void addAnimal()
	{

	}

	public void displayAnimalResults()
	{

	}

	public double calculateTotalWklyFood()
	{

	}

	public double calculateAvgDailyFood()
	{

	}

	public void displayAnimalsAtOrAboveAvgDF()
	{

	}

	public void writeAnimalsToFile()
	{

	}

}// end of RescueCenter Class
