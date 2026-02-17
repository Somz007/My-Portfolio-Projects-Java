package investcal;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
import javax.swing.JFrame;
/**
 *
 * @author 
 */
public class InvestCalculator {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        InvestFrameClass myFrameClass = new InvestFrameClass();
        
        myFrameClass.setVisible(true);
        myFrameClass.setSize(350, 500);
        myFrameClass.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}