//Using Loops. Write an application that asks a user to type 1, 2, 3, or 4. 
//When the user types 4, the program ends. 
//When the user types 1, 2, or 3, the program displays the message “Good job!” and then asks for another input. 
//When the user types anything else, the application issues an error message and then asks for another input. 
//Save the file as Input123.java.

import javax.swing.JOptionPane;
public class Input123 {
    public static void main(String[] args)
    {
        String input;
        int selection = 0;
        while(selection <= 4)
            {
                input = JOptionPane.showInputDialog(null, "Enter in either 1, 2, 3, or 4 to quit: ");
                selection = Integer.parseInt(input);
                if(selection == 1 || selection == 2 || selection == 3)
                {
                    JOptionPane.showMessageDialog(null, "Good Job!");
                }
                else if(selection == 4)
                {
                    System.exit(0);
                }
                else
                {
                    JOptionPane.showMessageDialog(null, "You have entered an invalid number, Please try again.");
                }
            }
        System.exit(0);
    }
}