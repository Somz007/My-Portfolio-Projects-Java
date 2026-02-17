/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package fillingsystem;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

/**
 *
 * @author Semeshan
 */
public class FillingSystem {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);
        String oneSentence;
        
        System.out.println("Enter your secrect: ");
        oneSentence = input.nextLine();
        
        FileWriter out = null;
        try{
            out = new FileWriter("Secrets.txt");
            out.write(oneSentence);
            out.close();
        }catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
    
}
