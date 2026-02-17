/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Semeshan
 */
abstract class Book {
    private String title;
    protected double price;
    
    public Book(String title) {
        this.title = title;
    }
    /**
     * @return the title
     */
    public String getTitle() {
        return title;
    }
    /**
     * @return the price
     */
    public double getPrice() {
        return price;
    }
    public abstract void setPrice();
}