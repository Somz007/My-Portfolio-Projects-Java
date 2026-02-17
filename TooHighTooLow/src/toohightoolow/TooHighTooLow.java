/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package toohightoolow;
import java.util.Random;
import java.util.Scanner;
/**
 *
 * @author Semeshan
 */
public class TooHighTooLow {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      
        // Create a random number generator
        Random randNum = new Random();
 
        // Use Scanner for getting input from user
        Scanner userInput = new Scanner(System.in);
       
        // Use the random generator to 
        // pick a number between 0 and 99 (inclusive)
        int num = randNum.nextInt(100);
        int guess = -1;

        // Loop until the user has guessed the number
        while (guess != num) {

            // Prompt the user for their next guess
            System.out.print("Enter Your Guess: ");
          
            // Read the users guess
            guess = userInput.nextInt();
          
            // Check if the guess is high, low or correct
            
            if (guess<num) 
            {
                // Guess is too low
                System.out.println("Too Low, Try Again"); 
            }
            
            else if (guess>num) 
            {
                // Guess is too high
                System.out.println("Too High, Try Again");
            } 
            
            else 
            {
                // Guess is correct !!
                System.out.println("Correct, The Number Was: " + num);
            }
        }
    }
}