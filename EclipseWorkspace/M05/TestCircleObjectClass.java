
public class TestCircleObjectClass
{// beginning of public Class
	public static void main(String[] args)
	{ // beginning of main
		System.out.println("Class of " + SimpleCircleA.getShape());
		int totalCircles = SimpleCircleA.getNumberOfObjects();
		System.out.println("Total number of circles: " + totalCircles);

		SimpleCircleA circle1 = new SimpleCircleA();
		System.out.println("Total number of circles: " + totalCircles);
		System.out.println("Circle 1 radius: " + circle1.getterRadius() + " area: " + circle1.getArea());

		SimpleCircleA circle2 = new SimpleCircleA(25);
		System.out.println("Total number of circles: " + totalCircles);
		System.out.println("Circle 1 radius: " + circle2.getterRadius() + " area: " + circle2.getArea());
		System.out.println("Total number of circles: " + totalCircles);

		// Add code to create a third circle
		// Call the method to print the number of circles
		// set the radius to a new value
		// print the area of the thrid circle

	}// end of public Class
} //

class SimpleCircleA
{// beginning of private Class simpleCircle

	private double radius;

	private static int numberOfObjects = 0;
	private static String shape = "circle";

	// constructor of a circle with radius 1
	public SimpleCircleA()
	{
		radius = 1;
		numberOfObjects++;
	}

	public SimpleCircleA(double radius)
	{
		this.radius = radius;
		numberOfObjects++;
	}

	public double getterRadius()// static Method
	{
		return radius;
		// you don't use the "this."
	}

	// fix the code below.
	public void setterRadius(double radius)// non-static Method
	// stored on the Stack
	{
		this.radius = radius;
		// stored on the heap
	}

	public double getArea()// non-static Method since Object needed
	{
		return radius * radius * Math.PI;
	}

	public static int getNumberOfObjects()// no Object created to do this Method(static)
	{
		return numberOfObjects;
	}

	public static String getShape()// no Object created to do this Method(static)
	{
		return shape;
	}

}// end of private Class
