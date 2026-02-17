/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
import javax.swing.JOptionPane;
/**
 *
 * @author Semeshan
 */
public class Quiz {
    /**
     * @param args the command line arguments
     */
    private static boolean Valid(String x)
    {
        x = x.toLowerCase();
        if(x.equals("a") || x.equals("b") || x.equals("c"))
        {
            return true;
        } 
        else
        {
            JOptionPane.showMessageDialog(null, "Please pick A, B, or C");
            return false;
        }
    }
    private static String Question(String[] y) 
    {
        String fmtQuestion = ""; // String to hold the formatted question
        String answer = "";
        
        for(int i = 0; i < y.length; i++)
            fmtQuestion += y[i] + "\n";
        
        do
        {
            answer = JOptionPane.showInputDialog(null, fmtQuestion);
            if(answer == null)
            {
                int quit = JOptionPane.showConfirmDialog(null, "Would you like to quit?", "Quit", JOptionPane.YES_NO_OPTION);
                if(quit == 0)
                    return "STOP";
                else
                    continue;
            }
        } 
        while (answer == null || !(Valid(answer)));
        return answer;
    }
    private static boolean Correct(String a, String b) // a = correct answer, b = user response
    {
        b = b.toUpperCase();
        if(a.equals(b)) 
        {
            JOptionPane.showMessageDialog(null, "Correct");
            return true;
        }
        else
        {
            JOptionPane.showMessageDialog(null, "The correct answer is: \n" + a);
            return false;
        }
    }
    public static void displayGrade(int c, int d)
    {
        int numberQuestions = c + d;
        String fmtGrade = "";
        int pointsPerQuestion = 100 / numberQuestions;
        int grade = c * pointsPerQuestion;
        
        fmtGrade += "You answered " + c + " correctly and " + d + " incorrectly";
        fmtGrade += "\nYour grade is: " + grade + "%";
        
        JOptionPane.showMessageDialog(null, fmtGrade);
    }

    public static void main(String[] args)
    {
        int i = 0; // iterator to be used later for the askQuestion loop
        int correct = 0; // number of correct answers
        int incorrect = 0; // number of incorrect answers
        String response = ""; // holds the answer the user supplied temporarily
        
        String[][] question = new String[10][4]; // Array to store questions
        String[] correctAnswer = new String[10]; // Array to store correct answers
        
        question[0][0] = "1.What is my favorite hobby?";
        question[0][1] = "A) Plumming";
        question[0][2] = "B) Wood Work";
        question[0][3] = "C) Gaming";
        correctAnswer[0] = "C";

        question[1][0] = "2.What type of gaming do I do?";
        question[1][1] = "A) Mobile Gaming";
        question[1][2] = "B) PC Gaming";
        question[1][3] = "C) Console Gaming";
        correctAnswer[1] = "B";

        question[2][0] = "3.The most played game I have played is?";
        question[2][1] = "A) Call of Duty Black Ops 2";
        question[2][2] = "B) Mario Brothers";
        question[2][3] = "C) Apex Legends";
        correctAnswer[2] = "C";

        question[3][0] = "4.Who's my favorite Legend to play as in Apex Legends";
        question[3][1] = "A) Gibby";
        question[3][2] = "B) Mirage";
        question[3][3] = "C) BloodHound";
        correctAnswer[3] = "C";

        question[4][0] = "5.What is my favorite map to play on in Apex Legends?";
        question[4][1] = "A) Kings Canyon";
        question[4][2] = "B) Worlds Edge";
        question[4][3] = "C) Storm Point";
        correctAnswer[4] = "A";

        question[5][0] = "6.What is my least favorite map to play on in Apex Legends?";
        question[5][1] = "A) Worlds Edge";
        question[5][2] = "B) Kings Canyon";
        question[5][3] = "C) Storm Point";
        correctAnswer[5] = "C";

        question[6][0] = "7.Which is the biggest map in Apex Legends?";
        question[6][1] = "A) Storm Point";
        question[6][2] = "B) Kings Canyon";
        question[6][3] = "C) Worlds Edge";
        correctAnswer[6] = "A";

        question[7][0] = "8.Which of my friends play with me in Apex Legends?";
        question[7][1] = "A) Jordan";
        question[7][2] = "B) Ross";
        question[7][3] = "C) Both of Above";
        correctAnswer[7] = "C";

        question[8][0] = "9.Which is more rare to get in Apex Legends?";
        question[8][1] = "A) Apex Coins";
        question[8][2] = "B) Legend Tokens";
        question[8][3] = "C) Heirloom Shards";
        correctAnswer[8] = "C";

        question[9][0] = "10.Who's the best Twitch Streamer that plays Apex Legends?";
        question[9][1] = "A) LuLu";
        question[9][2] = "B) Aceu";
        question[9][3] = "C) itsTimmiy";
        correctAnswer[9] = "B";
        
        // loop through the question array asking each one
        do 
        {
            response = Question(question[i]);
            if(response.equals("STOP"))
                return;
            if(Correct(correctAnswer[i], response))
                correct += 1;
            else
                incorrect += 1;
            i++;
        } 
        while(i < question.length);
        displayGrade(correct, incorrect);
    }
}