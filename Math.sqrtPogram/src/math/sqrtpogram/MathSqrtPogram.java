/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package math.sqrtpogram;
import java.util.Scanner;
/**
 *
 * @author Semeshan
 */
public class MathSqrtPogram {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner userInput = new Scanner(System.in);
        
        System.out.print("Enter a Number: ");
        
        int userInt = userInput.nextInt();
        
        System.out.printf("Your squre root of %d is: ", userInt);
        System.out.println(Math.sqrt(userInt));
    }
}
