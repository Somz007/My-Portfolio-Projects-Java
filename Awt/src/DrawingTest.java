/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
import javax.swing.*;
/**
 *
 * @author Semeshan
 */
public class DrawingTest {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        JFrame app = new JFrame();
        Drawing draw = new Drawing();

        app.setSize(300, 300);

        app.setVisible(true);
        
        app.add(draw);
    }
    
}
