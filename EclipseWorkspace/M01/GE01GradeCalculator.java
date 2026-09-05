// import utility package & Scanner Class
import java.util.Scanner;

public class GE01GradeCalculator 
{ // beginning of Class

	public static void main(String[] args)
	{ // beginning of mainMethod
	// declare & initialize category weights by assigning them to the category grade values.
	final double CLASS_PARTICIPATION = 0.15;
	final double GUIDED_EXPLORATIONS = 0.20;
	final double QUIZZES = 0.25;
	final double PROJECTS = 0.20;
	final double FINAL_DEMONSTRATION = 0.20;
	
	// display course categories & their weights
	System.out.println("The Course Categories & their Weights are");
	System.out.println("Class Participation: 15%");
	System.out.println("Guided Explorations: 20%");
	System.out.println("Quizzes: 25%");
	System.out.println("Projects: 20%");
	System.out.println("Final Demonstration: 20%");
	
	//construct a new object identified as inputForGrades
	Scanner inputForGrades = new Scanner (System.in);
	
	// prompt user to enter grade for C P
	System.out.println("Type your grade for Class Participation:");
	// construct double for the C P grade that user inputs
	double gradeForCP = inputForGrades.nextDouble();
	// prompt user to enter grade for G E
	System.out.println("Type your grade for Guided Explorations:");
	// construct double for the G E grade that user inputs
	double gradeForGE = inputForGrades.nextDouble();
	// prompt user to enter grade for Q
	System.out.println("Type your grade for Quizzes:");
	// construct double for the Q grade that user inputs
	double gradeForQ = inputForGrades.nextDouble();
	// prompt user to enter grade for P
	System.out.println("Type your grade for Projects:");
	// construct double for the P grade that user inputs
	double gradeForP = inputForGrades.nextDouble();
	//prompt user to enter grade for F D
	System.out.println("Type your grade for Final Demonstration");
	// construct double for the F D grade that user inputs
	double gradeForFD = inputForGrades.nextDouble();
	
	
	
	
		
		
		
		
		
		
		

	} // end of mainMethod

} // end of Class
