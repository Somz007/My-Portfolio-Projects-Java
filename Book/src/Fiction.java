/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Semeshan
 */
class Fiction extends Book{
    public Fiction(String title) {
        super(title);
    }
    @Override
    public void setPrice() {
        price=24.99;
    }
}