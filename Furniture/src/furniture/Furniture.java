/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package furniture;

import java.util.Scanner;
/**
 *
 * @author Semeshan
 */
public class Furniture {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner userInput = new Scanner(System.in);
        
        int attempt = 0;
        while(true){
            
            System.out.println("Select an option:");
            System.out.println("1. for Pine");
            System.out.println("2. for Oak");
            System.out.println("3. for Mahogany");
            int option = userInput.nextInt();
            attempt++;
            
            if(option == 1)
            {
                System.out.println("Wood: Pine");
                System.out.println("Table Price: R 100");
                break;
            }
            else if(option == 2)
            {
                System.out.println("Wood: Oak");
                System.out.println("Table Price: R 225");
                break;
            }
            else if(option == 3)
            {
                System.out.println("Wood: Mahogany");
                System.out.println("Table Price R 310");
                break;
            }
            else if(attempt == 3)
            {
                System.out.println("Table Price is: R0");
                return;
            }                 
        }
        userInput.close(); 
    }
}
