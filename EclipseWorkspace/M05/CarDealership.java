import java.util.Scanner;

//import Scanner Class
public class CarDealership
{// start of public Class
	public static void main(String[] args)
	{// start of main
		// construct an object identified as userInput
		Scanner userInput = new Scanner(System.in);

	}// end of main

}// end of public Class

class carsAtDealership
{// start of private Class carsAtDealership
	private String make;
	private String model;
	private double price;

	carsAtDealership(String make, String model, double price)
//constructor
	{
		this.make = make;
		this.model = model;
		this.price = price;
	}

//Method for returning(getter) the make String
	String getMake()
	{
		return make;
	}

//Method for returning(getter) the model String
	String getModel()
	{
		return model;
	}

//Method for returning(getter) the price String
	double getPrice()
	{
		return price;
	}

//Method for displaying car details using the instance variables
	void displayCarDetails(String make, String model, double price)
	{
		System.out.println("");
		System.out.println("");
		System.out.println("");
	}

}// end of private Class

class Dealerships
{// start of private Class
	private String name;
	private carsAtDealership[] cars;
}// end of private Class
