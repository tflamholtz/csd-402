/*
Tzvi Flamholtz
Assignment 2.2
12/13/2026
This is a rock paper scissor game
 * 
 */

package flamholtz_mod2_csd402;
// Import necessary utilities
import java.util.Scanner;
import java.util.Random;

// Main class
public class Rock {

	public static void main(String[] args) {
		
		// Create scanner for user input
		Scanner scanner = new Scanner(System.in);
		
		// Create randomizer 
		Random random = new Random();
		
		// Randomize computer pick
		int computerPick = random.nextInt(3)+1;
				
		// Print game rules		
		System.out.println("Let's play Rock Paper Scissors");
		System.out.println("For Rock select 1");
		System.out.println("For Paper select 2");
		System.out.println("For scissors select 3");
		System.out.println("Please make your selection:");
		
		// Receive user pick
		int userPick = scanner.nextInt();
		
		/* Call the getChoice function to turn the number
		 * into its actual value
		 * and display the choices
		 */
		System.out.println("You Chose: " + getChoice(userPick));
		System.out.println("The computer chose: " + getChoice(computerPick));
		
		/*
		 * If else statement to determine who won 
		 * and display the results
		 */
		if (userPick == computerPick) {
			System.out.println("It's a tie");
		}
		
		else if ((userPick == 1 && computerPick == 3) ||
				(userPick == 2 && computerPick == 1) ||
				(userPick == 3 && computerPick == 2)) {
			System.out.println("You Win");
		}
		
		else {
			System.out.println("You Lost");
		}
		
		// Close the scanner
		scanner.close();
	    }
	
	// function for converting each number to it's corresponding choice
	public static String getChoice(int pick) {
		
		if (pick == 1) {
			return "Rock";
		}
		else if (pick == 2) {
			return "Paper";
		}
		else {
			return "Scissors";
		}
		
		

	}

}
