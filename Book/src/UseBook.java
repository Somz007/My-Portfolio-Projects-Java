/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Semeshan
 */
public class UseBook {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Fiction Fiction=new Fiction("Fiction");
        Fiction.setPrice();
        NonFiction NonFiction=new NonFiction("NonFiction");
        NonFiction.setPrice();
        System.out.println("Title: "+Fiction.getTitle());
        System.out.println("Price: R"+Fiction.getPrice());

        System.out.println("Title: "+NonFiction.getTitle());
        System.out.println("Price: R"+NonFiction.getPrice());
    }   
}