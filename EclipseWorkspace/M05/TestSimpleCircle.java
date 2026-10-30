
public class TestSimpleCircle
{ // beginning of public Class
	public static void main(String[] args)
	{ // beginning of main
		// Create a circle with radius 1
		SimpleCircle circle1 = new SimpleCircle();
		System.out.println("The area of the circle of radius " + circle1.radius + " is " + circle1.getArea());

		// Create a circle with radius 25
		SimpleCircle circle2 = new SimpleCircle(25);
		System.out.println("The area of the circle of radius " + circle2.radius + " is " + circle2.getArea());

		// Create a circle with radius 125
		SimpleCircle circle3 = new SimpleCircle(125);
		System.out.println("The area of the circle of radius " + circle3.radius + " is " + circle3.getArea());

		// Modify circle radius
		circle2.radius = 100; // or circle2.setRadius(100)
		System.out.println("The area of the circle of radius " + circle2.radius + " is " + circle2.getArea());
	} // end of main
} // end of public Class

//Define the circle class with 2 constructors
class SimpleCircle
{ // beginning of private Class SimpleCircle
	private double radius;

//Construct(1) a circle with radius 1
	SimpleCircle()
	{
		radius = 1;
	}

//Construct(2) a circle with a specified radius
	SimpleCircle(double newRadius)
	{
		radius = newRadius;
	}

//Method for returning the area of this circle
	double getArea()
	{
		return radius * radius * Math.PI;
	}

//Method for returning the perimeter of this circle
	double getPerimeter()
	{
		return 2 * radius * Math.PI;
	}

//Method for setting a new radius for this circle
	void setRadius(double newRadius)
	{
		radius = newRadius;
	}

}// end of private Class SimpleCircle

	public static double releaseRadiusVar(double radius)
	{

	}
}