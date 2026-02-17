/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Semeshan
 */
class Main{
    public static void main(String [] args){
        
        Animals animal = new Animals();
        Animals pig = new Pig();
        Animals cat = new Cat();
        Animals dog = new Dog();
        Animals bird = new Bird();
        Animals lion = new Lion();
 
        animal.animalSound();
        pig.animalSound();
        cat.animalSound();
        dog.animalSound();
        bird.animalSound();
        lion.animalSound();
    }
}
