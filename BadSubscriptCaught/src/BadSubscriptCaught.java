/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author Semeshan
 */
public class BadSubscriptCaught {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String[] names = {"Semeshan", "Xavier", "Ross", "Eben", "Jordan", "Dylan", "Trent", "Kyle"};
        String integer;
        try
        {
            System.out.println("Please, enter an integer from 1 to 8 to display a name: ");
            Scanner userInput = new Scanner(System.in);
            integer = userInput.nextLine(); 
            int i = Integer.parseInt(integer);
            i = i-1;
            System.out.println(names[i]);
            userInput.close();
        }
        catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Your number is out of range");
        }
    } 
}