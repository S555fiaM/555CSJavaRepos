
public class L12Methods
{ // beginning of Class
	public static void main(String[] args)
	{ // beginning of mainMethod
		int i = 5;
		int j = 2;
		int k = max(i, j);
		System.out.println("The maximum between " + i + " and " + j + " is " + k);
	} // end of mainMethod

	// return the max between num1 & num2
	public static int max(int num1, int num2)
	{
		int result;
		if (num1 > num2)
		{
			result = num1;
		} else
		{
			result = num2;
		}
		return result;
	} // end of maxMethod

} // end of Class
