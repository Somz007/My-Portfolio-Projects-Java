package Circle;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
import java.awt.Graphics;
import javax.swing.JPanel;
import java.awt.Color;
/**
 *
 * @author Semeshan
 */
public class CircleCanvas extends JPanel{
    public void paintComponent(Graphics drawingPen){
        
        super.paintComponent(drawingPen);
        
        drawingPen.setColor(Color.RED);
        drawingPen.fillOval(80, 80, 100, 100);
    }
}