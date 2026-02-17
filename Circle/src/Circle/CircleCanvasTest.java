package Circle;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import javax.swing.JFrame;
/**
 *
 * @author Semeshan
 */
public class CircleCanvasTest {
    public static void main(String[] args){
        CircleCanvas redCircle = new CircleCanvas();
        
        JFrame drawCanvas = new JFrame();
        
        drawCanvas.add(redCircle);
        
        drawCanvas.setSize(275, 300);
        drawCanvas.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        drawCanvas.setVisible(true);
    }
}
