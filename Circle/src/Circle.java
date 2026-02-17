/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Semeshan
 */
public class Circle {
    
    private double radius = 1.0;
    private String color = "red";
    
    Circle(){
    }
    
    Circle(double radius){
        this.radius = radius;
    }
    
    /**
     *
     * @return
     */
    public double getRadius() {
        return radius;
    }
    
    /**
     *
     * @return
     */
    public double getArea() {
	return Math.PI  * radius * radius;
    }
}