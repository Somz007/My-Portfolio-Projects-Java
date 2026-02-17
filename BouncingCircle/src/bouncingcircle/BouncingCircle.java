/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bouncingcircle;

import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JFrame;
import javax.swing.JPanel;
/**
 *
 * @author Semeshan
 */
public class BouncingCircle extends JPanel{
    int x = 0, y = 0;
    int angleX = 1, angleY = 1;
    
    int speed = 25;
    
    private void move(){
        if (x + angleX < 0){
            angleX = speed;
        }else if (x + angleX > getWidth() - 50){
           angleX = -speed; 
        }else if (y + angleY < 0){
            angleY = speed;
        }else if (y + angleY > getHeight() - 50){
            angleY = -speed;
        }
        
        x = x + angleX;
        y = y + angleY;
    }
    
    @Override
    public void paint(Graphics g){
        super.paint(g);
        g.setColor(Color.RED);
        g.fillOval(x, y, 50, 50);
    }
    public static void main(String[] args) throws InterruptedException {
        JFrame frame = new JFrame("Moving Ball!!");
        
        BouncingCircle circle = new BouncingCircle();
        
        frame.add(circle);
        frame.setSize(400, 400);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        while(true){
            circle.move();
            circle.repaint();
            Thread.sleep(10);
        }
    }
}