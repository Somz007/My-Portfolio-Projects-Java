/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import javax.swing.*;
import java.awt.*;

/**
 *
 * @author Semeshan
 */
public class Drawing extends JPanel {

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
//        int a = getWidth();
//        int b = getHeight();

        int a = 300;
        int b = 0;

        for(int i = 0; i<=31; ++i)
        {
            g.drawLine(0, 0, a, b);
            
            a = a - 10;
            b = b + 10;
        }
//        g.drawLine(a, 0, 0, b);
    }
}