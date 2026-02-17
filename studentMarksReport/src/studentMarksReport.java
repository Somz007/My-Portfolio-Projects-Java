/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
import javax.swing.JOptionPane;
/**
 *
 * @author Ashlin
 */
public class studentMarksReport {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Student_Report stuInfo = new Student_Report();
        
            stuInfo.getStudentNumber();
            stuInfo.getTestResult();
            stuInfo.getAssignmentResult();
            stuInfo.getExamResult();
            stuInfo.print_report();
    }
}

class Student {
    
    int studentNumber;
    double testResult;
    double assignmentResult;
    double examResult;
    
    public Student(){
    }
    
    public Student(int studentNumber, double testResult, double assignmentResult, double examResult){
        
        this.studentNumber = studentNumber;
        this.testResult = testResult;
        this.assignmentResult = assignmentResult;
        this.examResult = examResult;
    }
    
    public void getStudentNumber(){
        try{
            studentNumber = Integer.parseInt(JOptionPane.showInputDialog("Enter Student Number: "));
        }
        catch(Exception x){
            JOptionPane.showMessageDialog(null, "Enter a Valid Number");
            getStudentNumber();
        }
    }
 
    public void getTestResult()
    {
        try{
            testResult = Double.parseDouble(JOptionPane.showInputDialog("Enter Test Mark: "));
        }
        catch(Exception x){
            JOptionPane.showMessageDialog(null, "Enter a Valid Number");
            getTestResult();
        }
    }
 
    public void getAssignmentResult(){
        try{
            assignmentResult= Double.parseDouble(JOptionPane.showInputDialog("Enter Assignment Mark: "));
        }
        catch(Exception x){
            JOptionPane.showMessageDialog(null, "Enter a Valid Number");
            getAssignmentResult();
        }
    }
    
    public void getExamResult(){
        try{
            examResult = Double.parseDouble(JOptionPane.showInputDialog("Enter Exam Mark: "));
        }
        catch(Exception x){
            JOptionPane.showMessageDialog(null, "Enter a Valid Number");
            getExamResult();
        }
    }
}
class Student_Report extends Student{
    
    public Student_Report(){
    }
    
    public Student_Report(int studentNumber, double testResult, double assignmentResult, double examResult){
        super(studentNumber, testResult, assignmentResult, examResult);
    }
    
    @Override
    public void getStudentNumber(){
        try{
            studentNumber= Integer.parseInt(JOptionPane.showInputDialog("Enter Student Number: "));
        }
        catch(Exception x)
        {
            JOptionPane.showMessageDialog(null, "Enter a Valid Number");
            getStudentNumber();
        }
    }
 
    @Override
    public void getTestResult(){
        try{
            testResult= Double.parseDouble(JOptionPane.showInputDialog("Enter Test Mark: "));
        }
        catch(Exception x){
            JOptionPane.showMessageDialog(null, "Enter a Valid Number");
            getTestResult();
        }
    }
    
    @Override
    public void getAssignmentResult(){
        try{
            assignmentResult= Double.parseDouble(JOptionPane.showInputDialog("Enter Assignment Mark: "));
        }
        catch(Exception x){
            JOptionPane.showMessageDialog(null, "Enter a Valid Number");
            getAssignmentResult();
        }
    }
    
    @Override
    public void getExamResult(){
        try{
            examResult= Double.parseDouble(JOptionPane.showInputDialog("Enter Exam Mark: "));
        }
        catch(Exception x){
            JOptionPane.showMessageDialog(null, "Enter a Valid Number");
            getExamResult();
        }
    }
    
    public void print_report(){
        JOptionPane.showMessageDialog(null, "Studnet Number: "+studentNumber+System.lineSeparator()
                +"Test Weight: "+testResult*0.25+"%"+System.lineSeparator()
                +"Assignment Weight: "+assignmentResult*0.25+"%"+System.lineSeparator()
                +"Exam Weight: "+examResult*0.5+"%"+System.lineSeparator()
                +"Total: "+(testResult*0.25+assignmentResult*0.25+examResult*0.5)+"%");
    }
}
