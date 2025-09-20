/*
 * Class: CMSC203
 * Instructor: Gary Thai
 * Description: ESP Game – guess the color selected by the computer.
 * Due:09/19/2025 
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from any source nor given my code to anyone.
 * Name: Saron Bahta
 */

import java.util.Scanner;       // Import Scanner for keyboard and file input
import java.io.*;               // Import File, FileWriter, PrintWriter classes
import java.util.Random;        // Import Random for selecting color

public class ESPGames {          // Class name must match the file name
    public static void main(String[] args) throws IOException {  // Main method with IOException for file work
        final String FILE_NAME = "/Users/sarontsehaye/eclipse-workspace/ESPGame/colors.txt";
        final int ROUNDS = 3;                    // Constant for how many guessing rounds

        Scanner keyboard = new Scanner(System.in); // Scanner for keyboard input
        Random rand = new Random();                // Random object to pick colors

        boolean keepPlaying = true; // Flag that controls the main game loop

        // Main loop: repeats until the user chooses to stop
        while (keepPlaying) {
            // ----- Display the main menu -----
            System.out.println("CMSC203 Assignment1: Test your ESP skills!");
            System.out.println("1. Show first 16 colors");
            System.out.println("2. Show first 10 colors");
            System.out.println("3. Show first 5 colors");
            System.out.println("4. Exit");
            System.out.print("Enter your option: ");
            int option = keyboard.nextInt();    // Read the user's menu option
            keyboard.nextLine();                // Clear the newline after nextInt()

            // If user chose 4, exit the program
            if (option == 4) break;

            // Read the colors from the file 
            File file = new File(FILE_NAME);          // Open colors.txt
            Scanner fileScan = new Scanner(file);     // Scanner to read file

            // Decide how many colors to display based on the option
            int maxColors = (option == 1) ? 16 : (option == 2 ? 10 : 5);

            System.out.println("\nHere are the available colors:");
            // Show only the color names (no numbers)
            for (int i = 1; i <= maxColors && fileScan.hasNext(); i++) {
                System.out.println(fileScan.nextLine());
            }
            fileScan.close(); // Close file after showing colors

            // Start the guessing rounds
            int correct = 0; // Counter for correct guesses

            for (int round = 1; round <= ROUNDS; round++) {
                System.out.println("\nRound " + round);
                System.out.println("I am thinking of one of the colors above…");

                // Pick a random number between 1 and maxColors
                int target = rand.nextInt(maxColors) + 1;

                // Reopen the file to find the randomly chosen color
                fileScan = new Scanner(new File(FILE_NAME));
                String chosen = ""; // Store the selected color

                // Loop to read until we reach the chosen color
                for (int i = 1; i <= target; i++) {
                    chosen = fileScan.nextLine();
                }
                fileScan.close(); // Close file after getting the color

                System.out.print("Enter your guess: ");
                String guess = keyboard.nextLine(); // Read the player's guess

                // Check if the guess matches the chosen color (ignore case)
                if (guess.equalsIgnoreCase(chosen)) {
                    correct++; // Increase score if guess is correct
                }

                // Reveal the computer's chosen color
                System.out.println("I was thinking of " + chosen + ".");
            }

            // Display results for this game 
            System.out.println("\nGame Over");
            System.out.println("You guessed " + correct + " out of " + ROUNDS + " colors correctly.");

            // Collect user information 
            System.out.print("Enter your name: ");
            String userName = keyboard.nextLine(); // Read user's name

            System.out.print("Describe yourself: ");
            String desc = keyboard.nextLine();     // Read user's description

            System.out.print("Due Date (MM/DD/YY): ");
            String due = keyboard.nextLine();      // Read due date

            //  Write results to output file 
            PrintWriter outFile = new PrintWriter(new FileWriter("EspGameResults.txt", true));
            outFile.println("Game Over");
            outFile.println("You guessed " + correct + " out of " + ROUNDS + " colors correctly.");
            outFile.println("Username: " + userName);
            outFile.println("User Description: " + desc);
            outFile.println("Due Date: " + due);
            outFile.println(); // Blank line for separation
            outFile.close();   // Close the output file

            // Ask if the user wants to continue
            System.out.print("\nWould you like to continue? (Yes/No): ");
            String again = keyboard.nextLine(); // Read Yes/No
            keepPlaying = again.equalsIgnoreCase("yes"); // Play again if Yes
        }

        keyboard.close(); // Close the keyboard Scanner before exiting
    }
}