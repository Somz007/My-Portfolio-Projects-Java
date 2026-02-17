/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package passwordok;
/**
 *
 * @author Semeshan
 */
public class PassWordOK {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    }

    static boolean passWordOK(String password) {
        
        if (!(password.length() >=6 && password.length() <=10)) {
            return false;
        }
        boolean lowercase = false;
        boolean uppercase = false;
        boolean digit = false;
        char[] pass = password.toCharArray();
        for (char ch : pass) {
            if(Character.isLowerCase(ch)){
                lowercase = true;
            }
            if(Character.isUpperCase(ch)){
                uppercase = true;
            }
            if(Character.isDigit(ch)){
                digit = true;
            }
        }
        if(lowercase&&uppercase&&digit){
            return true;
        }
        return false;
    }
}
    
