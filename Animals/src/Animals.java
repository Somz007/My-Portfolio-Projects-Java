/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Semeshan
 */
public class Animals {
    public void animalSound(){
        System.out.println("The animals make a sound");
    }
}

class Pig extends Animals{
    @Override
    public void animalSound(){
        System.out.println("The pig oinks");
    }
}

class Cat extends Animals{
    @Override
    public void animalSound(){
        System.out.println("The cat meows");
    }
}

class Dog extends Animals{
    @Override
    public void animalSound(){
        System.out.println("The Dog Barks");
    }
}

class Bird extends Animals{
    @Override
    public void animalSound(){
        System.out.println("The bird chirped");
    }
}

class Lion extends Animals{
    @Override
    public void animalSound(){
        System.out.println("The Lion roar");
    }
}