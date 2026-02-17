/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package slot.machine;
import java.util.Scanner;
import java.util.Random;

/**
 *
 * @author Semeshan
 */
public class SlotMachine {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Random random = new Random();
        Scanner userInput = new Scanner(System.in);
        
        int credits = 100;
        int creditsPlayed, num1, num2, num3, creditcounter;
        String playAgain = "";
        
        do { // Start of my do-while loop
            System.out.println("====================================================" 
            //Printing out a pattern
            + "\nWelcome to you will always lose\n"//Printing a statement
            + "====================================================");//Printing out a pattern
            
            System.out.println("Win big or go gome with nothing....\n"//Printing a statement
            + "====================================================");
            System.out.println("Get 3 of the same number double what you played\n"//Printing a statement
             + "===================================================================");//Printing out a pattern
            System.out.println("You currently have " + credits + " credits, How much would you like yo play?"//Printing a statement
            + "\n===================================================================");//Printing out a pattern
            
            creditsPlayed = userInput.nextInt(); // Reading the credits from the keyboard
            if (creditsPlayed > credits) { //Validating credits
                System.out.println("You seem to be too broke to do that, Good bye"//Printing a statement
                + "\nYou have cashed out " + credits + " credits"//Printing a statement
                + "\nCome lose again soon!!! hahaha");//Printing a statement
                break;// breaking the loop
            } else {//Else statement of the credit validating if statement
                num1 = random.nextInt(10) + 1; //generating a random number and storing it in a variable called num1
                num2 = random.nextInt(10) + 1; //generating a random number and storing it in a variable called num2
                num3 = random.nextInt(10) + 1; //generating a random number and storing it in a variable called num3
                System.out.println("Your numbers are....\n" + num1 + " " + num2 + " " + num3 + "\n" // Printing out the random numbers generated
                + "===================================================================");//Printing out a pattern
                if (num1 == num2 && num2 == num3 && num3 == num1) //Checking if the 3 random numbers are equal to one another
                {
                    credits = credits * 2;//multiplying the credits by 2 if the user won
                    System.out.println("Congratulations, you won. You now have " + credits + "credits"); // printing a statement
                } else {
                    credits = credits - creditsPlayed;//subtracting played credits from original credits
                    System.out.println("You lost that one!!!hahah"// printing a statement
                    + "\nWould you like to play again? Y/N");// printing a statement
                    playAgain = userInput.next();// Reading input from the keyboard
                }
                    if (credits == 0) { //Validating credits
                        System.out.println("You seem to be too broke to do that, Good bye" // printing a statement
                    + "\nYou have cashed out " + credits + " credits"// printing a statement
                    + "\nCome lose again soon!!! hahaha");// printing a statement
                    break; 
                    }
            }
        } while (credits != 0 && credits > 0 && playAgain.equals("Y") || playAgain.equals("y")); //While oop validation
    }
}
