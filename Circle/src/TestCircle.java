/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Semeshan
 */
public class TestCircle {
    
    double radius = 2.0;
    
    TestCircle() {
    }
    
    TestCircle(double radius){
        this.radius = radius;
    }
    
    public double getRadius() {
        return radius;
    }
    
    public double getArea() {
	return Math.PI  * radius * radius;
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Circle myObj = new Circle();
        myObj.getRadius();
        myObj.getArea();
        System.out.println("The radius of the circle is " + myObj.getRadius() + " and the area of the circle is " + myObj.getArea());
        
        TestCircle myObj2 = new TestCircle();
        myObj2.getRadius();
        myObj2.getArea();
        System.out.println("The radius of the circle is " + myObj2.getRadius() + " and the area of the circle is " + myObj2.getArea());
    }
    
}
