/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package balance;

import java.util.*;
/*
 * @author Semeshan
 */
public class Balance {
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        
        Scanner userInput = new Scanner(System.in);
        
	int randomBalances[] = new int[2];
	
        Random randomInt = new Random();
		
        randomBalances[0] = randomInt.nextInt(100) + 1;
	randomBalances[1] = randomInt.nextInt(100) + 1;
	
        System.out.println("1. Display checking account balance");
	System.out.println("2. Display savings account balance");
	System.out.print("Your choice: ");
	int choice = userInput.nextInt();
        
	if (choice == 1){
            if (randomBalances[0]>randomBalances[1]){
                System.out.println("Checking Balance is " + randomBalances[0]);
                System.out.println("Checking Account Balance is bigger than Savings Account Balance");
                System.out.println("Savings Account Balance is lower than Checking Account balance");
            }
            else{
                System.out.println("Checking Balance is " + randomBalances[0]);
                System.out.println("Checking Account Balance is lower than Savings Account Balance");
                System.out.println("Savings Account Balance is bigger than Checking Account balance");
                
            }
        }
        else if(choice == 2){
            if(randomBalances[1] < randomBalances[0]){
                System.out.println("Savings Balance is " + randomBalances[1]);
                System.out.println("Savings Account Balance is bigger than Checking Account balance");
                System.out.println("Checking Account Balance is lower than Savings Account Balance");
                
            }
            else{
                System.out.println("Savings Balance is " + randomBalances[1]);
                System.out.println("Savings Account Balance is lower than Checking Account balance");
                System.out.println("Checking Account Balance is bigger than Savings Account Balance");
            }
        }
        userInput.close();
    }
}

