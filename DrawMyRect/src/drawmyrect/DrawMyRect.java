/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package drawmyrect;

import java.awt.Graphics;
import javax.swing.*;
/**
 *
 * @author Semeshan
 */
public class DrawMyRect extends JPanel{
    
    public void paint(Graphics g){
        g.drawRect(50, 35, 150, 150);  
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        JFrame f = new JFrame("Draw a rectangle");
        f.getContentPane().add(new DrawMyRect());
        f.setSize(250, 250);
        f.setVisible(true);
        f.setResizable(false);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}