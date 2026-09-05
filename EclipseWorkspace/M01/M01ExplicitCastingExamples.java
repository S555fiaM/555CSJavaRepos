
public class M01ExplicitCastingExamples 
{ // beginning of Class
	public static void main(String[] args) 
	{ // beginning of mainMethod
		
		
	//correct way to explicitly cast example
	// declare double variable identified as preciseValue w a double value.
	double preciseValue = 56.78;
	// explicitly cast the double variable into a int.
	int wholeNumber = (int)preciseValue;
	
	System.out.println("Original double value: " + preciseValue);
	System.out.println("After explicitly casting the double into an int: " + wholeNumber );
	
	
	
	// declare double constant to store value of 100.
	final int RANDOM_MULTIPLIER = 100;
	// declare double & initialize it by assigning to a value that 
	// Math Class using .random Method generates: (0.0-0.99)
	double randomGeneratedNum = Math.random();
	// explicitly cast the generated number: (0.0-0.99) that is
	// multiplied by the constant value: 100 to an int.
	int newNumber = (int) (randomGeneratedNum * RANDOM_MULTIPLIER);
	
	
	
	//Numeric type conversion examples
	System.out.println("3 / 2 = " + (3/2) );
	System.out.println("3 / 2.0 = " + (3/2.0) );
	System.out.println("3.0 / 2 = " + (3.0/2) );
	System.out.println("3.0 / 2.0 = " + (3.0/2.0) );
	
	int hoursWorked = 8;
	double hourlyRate = 24.50;
	double totalPay = (hoursWorked * hourlyRate);
	
	
	System.out.println("Your total pay for the day is: " + totalPay);
	
	
	
	
	
	
	
	
	} // end of mainMethod
} // end of Class
