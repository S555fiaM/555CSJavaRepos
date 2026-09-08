import java.util.Scanner;
public class SubtractionQuiz 
{ // beginning of Class
	public static void main(String[] args)
	{ // beginning of mainMethod
		
		  // 1. Generate two random single-digit integers
	    int number1 = (int)(Math.random() * 10);
	    int number2 = (int)(Math.random() * 10);

	    // 2. If number1 < number2, swap number1 with number2
	    if (number1 < number2) 
	    { // beginning of if
	      int temp = number1;
	      number1 = number2;
	      number2 = temp;
	      System.out.println("Temp value is " + temp);
	    } // end of if
	    
	    // 3. Prompt the student to answer "what is number1 – number2?"
	    System.out.print
	      ("What is " + number1 + " - " + number2 + "? ");
	    Scanner input = new Scanner(System.in);
	    int answer = input.nextInt();

	    // 4. Grade the answer and display the result
	    if (number1 - number2 == answer)
	    { // beginning of if
	      System.out.println("You are correct!");
	    } // end of if
	    else 
	    { // beginning of else
	      System.out.println("Your answer is wrong.");
	      System.out.println(number1 + " - " + number2 + 
	        " should be " + (number1 - number2)); 
	    } // end of else
	      input.close();
	  
	} // end of mainMethod
} // end of Class
