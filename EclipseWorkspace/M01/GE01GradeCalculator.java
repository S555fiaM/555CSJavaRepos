/*
 *  Name: Sophia Marquez
 *  Class: CS1050-003 T/TH
 *  Description: Guided Exploration 01      
 *  The program will calculate a final grade for this class based on the category weights 
 */

// import utility package & Scanner Class
import java.util.Scanner;

public class GE01GradeCalculator
{ // beginning of Class

	public static void main(String[] args)
	{ // beginning of mainMethod
		// declare & initialize category weights by assigning them to the category grade
		// values.
		final double CLASS_PARTICIPATION = 0.15;
		final double GUIDED_EXPLORATIONS = 0.20;
		final double QUIZZES = 0.25;
		final double PROJECTS = 0.20;
		final double FINAL_DEMONSTRATION = 0.20;

		// display welcome message & an explanation of the program.
		System.out.println("Welcome to the Course Grade Calculator!");
		System.out.println(
				"This program calculates your final course grade using the weighted grades from each course category. ");

		// construct an object identified as inputForName.
		Scanner inputForNames = new Scanner(System.in);

		// prompt user to enter their first name.
		System.out.println("Enter your first name: ");
		String firstName = inputForNames.next();
		// prompt user to enter their last name.
		System.out.println("Enter your last name:");
		String lastName = inputForNames.next();

		// display course categories & their weights.
		System.out.println("\nThe Course Categories & their Weights are");

		System.out.println("Class Participation: " + CLASS_PARTICIPATION + "%");
		System.out.println("Guided Explorations: " + GUIDED_EXPLORATIONS + "%");
		System.out.println("Quizzes: " + QUIZZES + "%");
		System.out.println("Projects: " + PROJECTS + "%");
		System.out.println("Final Demonstration: " + FINAL_DEMONSTRATION + "%");

		// construct a new object identified as inputForGrades.
		Scanner inputForGrades = new Scanner(System.in);

		// prompt user to enter grade for each individual course category.
		// create variable to store each individual course category grade inputed by
		// user.
		System.out.println("Type your grade for Class Participation:");
		double gradeForCP = inputForGrades.nextDouble();
		System.out.println("Type your grade for Guided Explorations:");
		double gradeForGE = inputForGrades.nextDouble();
		System.out.println("Type your grade for Quizzes:");
		double gradeForQ = inputForGrades.nextDouble();
		System.out.println("Type your grade for Projects:");
		double gradeForP = inputForGrades.nextDouble();
		System.out.println("Type your grade for Final Demonstration:");
		double gradeForFD = inputForGrades.nextDouble();

		// calculate the percentage for C P by multiplying the user input for that
		// category & the course weight. & store as double
		double percentForCP = (gradeForCP * CLASS_PARTICIPATION);
		// calculate the percentage for G E & store as double
		double percentForGE = (gradeForGE * GUIDED_EXPLORATIONS);
		// calculate the percentage for Q & store as double
		double percentForQ = (gradeForQ * QUIZZES);
		// calculate the percentage for P & store as double
		double percentForP = (gradeForP * PROJECTS);
		// calculate the percentage for F D & store as double
		double percentForFD = (gradeForFD * FINAL_DEMONSTRATION);

		// calculate the final grade using the stored percentages
		double finalGrade = (percentForCP + percentForGE + percentForQ + percentForP + percentForFD);

		// display all course category percentages & the final overall grade
		System.out.println("Your Class Participation percentage is " + percentForCP);
		System.out.println("Your Guided Explorations percentage is " + percentForGE);
		System.out.println("Your Quizzes percentage is " + percentForQ);
		System.out.println("Your Projects percentage is " + percentForP);
		System.out.println("Your Final Demostration percentage is " + percentForFD);
		System.out.println("Student: " + firstName + " " + lastName);
		System.out.println("Your overall course Final Grade is " + finalGrade + "%" + "!");

		// multi-way if/else statement
		if (finalGrade >= 90)
		{
			System.out.println("You got an A! ");
		} else if (finalGrade >= 80)
		{
			System.out.println("You got a B! ");
		} else if (finalGrade >= 70)
		{
			System.out.println("You a C! ");
		} else if (finalGrade >= 60)
		{
			System.out.println("You got a D! ");
		} else
		{
			System.out.println(" You got an F, retake the class. ");
		}

		// close all Scanner Classes
		inputForNames.close();
		inputForGrades.close();
	} // end of mainMethod
} // end of Class
