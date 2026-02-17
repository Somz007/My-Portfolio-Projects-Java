/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package drawmycircle;

import java.awt.Graphics;
import javax.swing.*;
/**
 *
 * @author Semeshan
 */
public class DrawMyCircle extends JPanel{
    
    public void paint(Graphics g){
        g.drawOval(50, 40, 150, 150);  
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        JFrame f = new JFrame("Draw a circle");
        f.getContentPane().add(new DrawMyCircle());
        f.setSize(250, 250);
        f.setVisible(true);
        f.setResizable(false);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}