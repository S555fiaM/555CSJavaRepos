import java.util.Scanner;

//import Scanner Class
public class CarDealership
{// start of public Class
	public static void main(String[] args)
	{// start of main
		// construct an object identified as userInput
		Scanner userInput = new Scanner(System.in);

		Cars car1 = new Cars("Toyota", "Supra Mk5", 65.200);
		Cars car2 = new Cars("Nissan", "Skyline R34", 23.000);

		car1.displayCarDetails();

	}// end of main

}// end of public Class

class Cars
{// start of private Class
	// instance variables (attributes) of a car
	private String make;
	private String model;
	private double price;

	Cars(String make, String model, double price)
	// constructor
	{
		this.make = make;
		this.model = model;
		this.price = price;
	}

	String getMake()
	// Method for accessing(getter) the make String
	{
		return make;
	}

	String getModel()
	// Method for accessing(getter) the model String
	{
		return model;
	}

	double getPrice()
	// Method for accessing(getter) the price String
	{
		return price;
	}

	void displayCarDetails()
	// Method for displaying car details using the instance variables
	{
		System.out.println(make + " " + model + " " + price);

	}

}// end of private Class carsAtDealership

class Dealership
{// start of private Class
	// instance variables (attributes of a dealership)
	private String name;
	private CarsAtDealership[] cars;
	private int currentNumOfCars;

	Dealership(String name, int currentNumOfCars)
//constructor
	{
		this.name = name;
		this.currentNumOfCars = currentNumOfCars;
	}

	String getDealershipName()
//Method for accessing(getter) the name String
	{
		return name;
	}

	void addCar(int currentNumOfCars)
//Instance Method for adding more cars
	{

	}

	Cars findMostExpensiveCar(double price)
//Instance Method for finding the most expensive car at the dealership
	{

	}

	void displayCarsAtDealerShip()
//Instance Method for displaying all cars at dealership
	{

	}

}// end of private Class
