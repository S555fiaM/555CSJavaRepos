/*
 * Name: Sophia Marquez
 * Class: CS1050 T/TH
 * Description: Animal Rescue Center Analysis - Iteration 02
 */
public class AnimalRescue02
{// start of public Class
	public static void main(String[] args)
	{// start of main
		programOverview();

	}// end of main

	public static void programOverview()
	{
		System.out.println("**************************************");
		System.out.println("Animal Rescue Center Analysis");
		System.out.println("**************************************");
		System.out.println("Reads animal information from a text file");
		System.out.println("Calculates average daily & total weekly food");
		System.out.println("Displays each animal's weight category & weekly food");
		System.out.println("Writes rescue information and analysis to a file");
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
