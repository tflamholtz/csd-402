/* Tzvi Flamholtz
 * 12/5/2026
 * Assignment 1.3
 * This program calculates the energy needed to heat water
 * from one temperature to another
 */

package myproject;

// Import the scanner class for user input
import java.util.Scanner;

// Define the main class
public class WaterEnergy {

	// Start main program execution
	public static void main(String[] args) {
		
		// Create scanner object to recieve input
		Scanner scanner = new Scanner(System.in);
		
		// Print welcome message
		System.out.println("This program calculates the energy needed to convert water from one temperature to another.");
		
		// Get initial temp, final temp, and mass of water and assign them to variables
		System.out.println("Please enter the initial temperature in Celsius:");
		
		double initialTemp = scanner.nextDouble();
		
		System.out.println("Please enter the final temperature in Celsius:");
		
		double finalTemp = scanner.nextDouble();
		
		System.out.println("Please enter the amount of water in kilograms:");
		
		double waterMass = scanner.nextDouble();
		
		
		// Calculate the energy needed
		double energy = waterMass * (finalTemp - initialTemp) * 4184;
		
		//Print the amount of energy needed
		System.out.println("The amount of energy to heat " + waterMass +
				" kilograms of water from " + initialTemp +
				" degrees Celsius to " + finalTemp +
				" degrees Celsius is " + energy + " joules.");
		
		// Close the scanner
		scanner.close();
		
	}

}
