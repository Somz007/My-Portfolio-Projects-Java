/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
import javax.swing.*;
/**
 *
 * @author Semeshan
 */
public class TryToParseDouble {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        double userInputDouble = 0.0;
        
        while (userInputDouble != 99.0)
        {
           try 
           {
               String inputString = JOptionPane.showInputDialog(null, 
                   "Please enter a floating point number\nTo quit enter 99");
               userInputDouble = Double.parseDouble(inputString);
           }
           catch(NumberFormatException exception)
           {
                userInputDouble = 0;
                JOptionPane.showMessageDialog(null, "Error!\nYou must enter a number");
           }
           if (userInputDouble == 99.0)
                JOptionPane.showMessageDialog(null, "Goodbye!");
           else 
               JOptionPane.showMessageDialog(null, "You had entered " + userInputDouble);
        }
    }
}