import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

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

		// Test 1: rescue2.txt
		String fileName = "rescue2.txt";
		// declares a String var identified as the input text file name
		try
		{
			RescueCenter rescue = new RescueCenter("Sofia's Rescue", 6);
			// construct RescueCenter object identified as rescue
			System.out.println("Reading file: " + fileName);
			rescueSetUp(fileName, rescue);
			// call rescueSetUp Method
			runAnalysis(rescue);
			// call runAnalysis Method
			System.out.println("Ending Analysis for: " + rescue.getRescueName() + ("\n"));
		} catch (FileNotFoundException exception)
		{
			System.out.println("Error: Unable to find file " + fileName);
		}

		programOverview();

		// Test 2: rescue1.txt
		fileName = "rescue1.txt";
		try
		{
			RescueCenter rescue = new RescueCenter("The CS Rescue", 4);
			System.out.println("Reading file: " + fileName);
			rescueSetUp(fileName, rescue);
			runAnalysis(rescue);
			System.out.println("Ending Analysis for: " + rescue.getRescueName() + ("\n"));
		} catch (FileNotFoundException exception)
		{
			System.out.println("Error: Unable to find file " + fileName);
		}
		System.out.println("\nEnd of program");
	}// end of main

	/**
	 * @param String fileName, RescueCenter rescue
	 * @Return void Methods purpose is to read in info from a file, constructs
	 *         Animal Objects & stores them in animal Array by the addAnimal Method
	 */
	public static void rescueSetUp(String fileName, RescueCenter rescue) throws FileNotFoundException
	{// start of Method
		File inputFile = new File(fileName);
		Scanner fileScanner = new Scanner(inputFile);

		while (fileScanner.hasNext())
		{// start of while loop
			String name = fileScanner.next();
			String species = fileScanner.next();
			double weight = fileScanner.nextDouble();
			double dailyFoodAmount = fileScanner.nextDouble();

			// construct Animal object identified as animal
			Animals animal = new Animals(name, species, weight, dailyFoodAmount);
			rescue.addAnimal(animal);
		} // end of while loop
		fileScanner.close();
		// close fileScanner
	}// end of rescueSetUp Method

	public static void runAnalysis(RescueCenter rescue) throws FileNotFoundException
	{// start of Method
		rescue.displayRescueCenterAnimalSummary();
		System.out.println("\n========== " + rescue.getRescueName() + " Food Analysis ==========");
		System.out.println("Total number of animals: " + rescue.getAnimalCount());
		System.out.printf("Total weekly food required: %.2f cups%n", rescue.calculateTotalWklyFood());
		double avgDailyFood = rescue.calculateAvgDailyFood();
		System.out.printf("Average daily food amount: %.2f cups%n", avgDailyFood);
		rescue.displayAnimalsAtOrAboveAvgDF();
		System.out.println("========================================");

		String outFileName = rescue.getRescueName().replace(" ", "") + ".txt";
		rescue.writeAnimalsToFile(outFileName);
	}// end of runAnalysis Method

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
	 *         weekly food amount using the dailyFoodAmount instance var.
	 */
	public double calculateWklyFood()
	{// start of Method
		double wklyFoodAmount = dailyFoodAmount * 7;
		return wklyFoodAmount;
	}// end of calculateWklyFood Method

	/**
	 * @param
	 * @return String weightCategory Methods purpose is to categorize an animals
	 *         weight into a category.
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
	 * @return Method is void, only purpose is to display data to the console by
	 *         accumulating data from the Animal Class var.
	 */
	public void accumlateAnimalClassAnalysis()
	{// start of Method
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

	RescueCenter(String rescueName, int maxNumAnimals)
	{// constructor for instance variables
		this.rescueName = rescueName;
		this.animalCount = 0;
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
	 * @param animal1 Method will store an object in animal Array by the
	 *                incrementing of animalCount value index.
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

	/**
	 * @return Method is void, only purpose is to display the instance vars apart of
	 *         the RescueCenter Class & all of the data in the
	 *         accumlateAnimalClassAnalysis Method from the Animals Class by the for
	 *         loop incrementing through each animal Object Array.
	 */
	public void displayRescueCenterAnimalSummary()
	{
		System.out.println("========== " + rescueName + " summary ==========");
		System.out.println("Max number of animals that the rescue holds: " + maxNumAnimals);
		System.out.println("Current number of animals at the rescue: " + animalCount + "\n");
		// instance var from RescueCenter Class will display once

		for (int index = 0; index < animalCount; index++)
		{// the data inside the accumlateAnimalClassAnalysis Method will display by
			// incrementing through each animal Object Array
			animal[index].accumlateAnimalClassAnalysis();
		} // end of for loop
	}// end of displayRescueCenterAnimalSummary

	/**
	 * @param
	 * @return double totalWklyFood Method calculates each animal objects' weekly
	 *         food amount.
	 */
	public double calculateTotalWklyFood()
	{// start of Method
		double totalWklyFood = 0.0;
		// declare var to store the calculated value
		for (int index = 0; index < animalCount; index++)
		{// will loop through each stored animal Object til the last one
			totalWklyFood += animal[index].calculateWklyFood();
			// uses Animal Class method to add each animal Objects' weekly food amount into
			// the var
		} // end of for loop
		return totalWklyFood;
	}// end of calculateTotalWklyFood Method

	/**
	 * @return double avgDailyFood Methods purpose is to calculate the average daily
	 *         food amount of all animals at the rescue.
	 */
	public double calculateAvgDailyFood()
	{// start of Method
		double dailyFoodSum = 0.0;
		// declare var to store the sum added during for loop
		double avgDailyFood = 0.0;
		// declare var to store the calculated value
		for (int index = 0; index < animalCount; index++)
		{
			dailyFoodSum += animal[index].getDailyFoodAmount();
			// each animals dailyFood will be added to the sum as the for loop increments
			// through each animal object array
		} // end of for loop
		avgDailyFood = dailyFoodSum / animalCount;
		// avgDailyFood will store the added up sum divided by the # of animals at the
		// rescue
		return avgDailyFood;
	}// end of calculateAvgDailyFood Method

	/**
	 * @return Method is void Methods purpose is to display the animals at the
	 *         rescue who are above or at the avg daily food amount.
	 */
	public void displayAnimalsAtOrAboveAvgDF()
	{// start of Method
		double avgDailyFood = calculateAvgDailyFood();
		// calls calculateAvgDailyFood Method to use returned var
		System.out.println("Animals at or above the average daily food amount:");

		for (int index = 0; index < animalCount; index++)
		{// start of for loop
			if (animal[index].getDailyFoodAmount() >= avgDailyFood)
			{// if the avgDailyFood value stored in the animal Object Array is greater than
				// or equal to the avg
				System.out.println(animal[index].getName() + ": " + animal[index].getDailyFoodAmount() + " cups");
			} // end of one way if statement
		} // end of for loop
	}// end of Method

	public void writeAnimalsToFile(String outputFileName) throws FileNotFoundException
	{// start of Method
		// construct PrintWriter Object identified as outFileName
		PrintWriter outFileName = new PrintWriter(outputFileName);

		outFileName.println("========== " + rescueName + " Food Analysis ==========");
		outFileName.println("Total number of animals at rescue: " + animalCount);
		outFileName.printf("Total weekly food required: %.2f cups%n", calculateTotalWklyFood());
		double avgDailyFood = calculateAvgDailyFood();
		outFileName.printf("Average daily food amount: %.2f cups%n", avgDailyFood);
		outFileName.println("Animals at or above the average daily food amount:");

		for (int index = 0; index < animalCount; index++)
		{// start of for loop
			if (animal[index].getDailyFoodAmount() >= avgDailyFood)
			{// start of if
				outFileName.println(animal[index].getName() + ": " + animal[index].getDailyFoodAmount() + " cups");
			} // end of if
		} // end of for loop

		outFileName.close();
		// close outFileName
	}// end of writeAnimalsToFile Method

}// end of RescueCenter Class
