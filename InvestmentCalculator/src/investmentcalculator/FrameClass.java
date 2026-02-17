/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package investmentcalculator;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.DecimalFormat;
import java.util.ArrayList;
import javax.swing.ButtonGroup;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
/**
 *
 * @author Semeshan
 */
public class FrameClass extends JFrame{
    //declaring variables to hold data for report
    private String investmentPeriod;
    private double rateOfInvestment;
    private int yearsInvested = 0;
    double finalAmount;
    //arrayList to save the info to a text file
    private ArrayList<String> dataToFile = new ArrayList<String>();
    //variable to hold last index for components on the right handside
    private int lastIndex = 0;
    //declaring a menu bar
    private JMenuBar mainMenuBar = new JMenuBar();
    //array to hold JMenu Titles or Names
    private String JMenuNames[]={"File","Tools"};
    private ArrayList<JMenu> myMenus = new ArrayList<JMenu>();
    //declaring a array to hold MenuItem names
    private String JMenuItemNames[]={"Save","Exit","Calculate","Clear"};
    private ArrayList<JMenuItem> myMenuItems = new ArrayList<JMenuItem>();
    //declare labels
    private String labelNames[]={"Customer Name: ", "Enter Amount: ", "Select Type: ", "Select Term: "};
    //arraylist to store lables
    private ArrayList<JLabel> myLabels = new ArrayList<JLabel>();
    //declaring the TextFields
    private int numberOfTextFields = 2;
    private ArrayList<JTextField> myTextFields = new ArrayList<JTextField>();
    //declaring the ComboBox
    private int numberOfComboBoxes = 1;
    private ArrayList<JComboBox> myComboBox = new ArrayList<JComboBox>();
    //array to hold radioButton Names
    private String radioButtonNames[]={"5 Years","10 Years","15 Years"};
    private ArrayList<JRadioButton> myRadioButtons = new ArrayList<JRadioButton>();
    private ButtonGroup buttonGroup1 = new ButtonGroup();
    //constructor
    public FrameClass(){
        //set the layout
        this.setLayout(null);
        this.setTitle("Investment Calculator");
        //for loop to add an position labels
        for(int i=0;i<labelNames.length;i++)
        {
            //adding labels to array list
            myLabels.add(new JLabel(labelNames[i]));
            //Positioning and sizing JLabels
            ((JLabel)(myLabels.toArray()[i])).setBounds(5, (i*70)+50, 120, 40);
            //adding labels to Frame
            this.add((JLabel)(myLabels.toArray()[i]));
        }
        //for loop to add JMenu to a menu bar
        for(int i=0;i<JMenuNames.length;i++)
        {
            //adding JMenus to arraylist
            myMenus.add(new JMenu(JMenuNames[i]));
            //adding JMenus in a MenuBar
            mainMenuBar.add((JMenu)(myMenus.toArray()[i]));
            //positioning and sizing MenuBar
            mainMenuBar.setBounds(0, 0, 450, 20);
            //adding a MenuBar in Frame
            this.add(mainMenuBar);
        }
        //adding the menu items in menus
        for(int i=0;i<JMenuItemNames.length;i++)
        {
            //adding menu items to array list
            myMenuItems.add(new JMenuItem(JMenuItemNames[i]));
            //if statement to vaildate JMenuItems
            if(i<2)
                mainMenuBar.getMenu(0).add((JMenuItem)myMenuItems.toArray()[i]);
            if(i>1)
                mainMenuBar.getMenu(1).add((JMenuItem)myMenuItems.toArray()[i]);
        }
        //calling a method to add ActionListener to menuItems
            menuItemsActionListener();
        //for loop for adding text fields
        for(int i=0;i<numberOfTextFields;i++)
        {
            myTextFields.add(new JTextField());
            //size and position the textFields
            ((JTextField)myTextFields.toArray()[i]).setBounds(150, lastIndex=((i*70)+55), 180, 30);
            //asigning textFields in Frame
            this.add((JTextField)myTextFields.toArray()[i]);
        }
        //for loop for adding ComboBox
        for(int i=0;i<numberOfComboBoxes;i++)
        {
            myComboBox.add(new JComboBox());
            //adding values to Combox
            ((JComboBox)myComboBox.toArray()[i]).addItem("Moderate");
            ((JComboBox)myComboBox.toArray()[i]).addItem("Aggressive");
            //size and position the textFields
            ((JComboBox)myComboBox.toArray()[i]).setBounds(150, lastIndex=(lastIndex+70), 180, 30);
            //asigning textFields in Frame
            this.add((JComboBox)myComboBox.toArray()[i]);
        }
        //calling a method to get ActionPerforment
            comboBoxActionListener();
        //adding and positioning radio buttons
        for(int i=0;i<radioButtonNames.length;i++)
        {
            //adding radio button to array list
            myRadioButtons.add(new JRadioButton(radioButtonNames[i]));
            //adding Radio buttons into a button group
            buttonGroup1.add((JRadioButton)myRadioButtons.toArray()[i]);
            //positioning and sizing Radio Buttons
            ((JRadioButton)myRadioButtons.toArray()[i]).setBounds(150, lastIndex=(lastIndex+70), 100, 30);
            //adding radio buttons to Frame
            this.add((JRadioButton)myRadioButtons.toArray()[i]);
        }
        //calling a method to get action Performed
            radioButtonListener();
    }
    //this method response to radio button events
    private void radioButtonListener() 
    {
        for(int i=0;i<radioButtonNames.length;i++)
        {
            //adding action Listener to radio Buttons
            ((JRadioButton)myRadioButtons.toArray()[i]).addActionListener(
                new ActionListener()
                {
                    @Override
                    public void actionPerformed(ActionEvent e) 
                    {
                        for(int i=0;i<radioButtonNames.length;i++)
                        //if statement to check the exact clicked button
                        if(e.getSource()==((JRadioButton)myRadioButtons.toArray()[i]))
                        {
                            investmentPeriod = ((JRadioButton)myRadioButtons.toArray()[i]).getText();
                            yearsInvested = Integer.parseInt(investmentPeriod.replaceAll(" Years", ""));
                        }
                        
                    }       
                }
            );
        }
    }
    //this method response to combo box events
    private void comboBoxActionListener() 
    {
        for(int i=0;i<numberOfComboBoxes;i++)
        
        //get the combo box
        ((JComboBox)myComboBox.toArray()[i]).addActionListener
        (
            new ActionListener()
            {
                @Override
                public void actionPerformed(ActionEvent e) 
                {
                    for(int i=0;i<numberOfComboBoxes;i++)
                    if(e.getSource()==((JComboBox)myComboBox.toArray()[i]))
                    {
                        if(((JComboBox)myComboBox.toArray()[i]).getSelectedIndex()==0)
                        {
                            rateOfInvestment =0.1;
                        }else if(((JComboBox)myComboBox.toArray()[i]).getSelectedIndex()==1)
                        {
                            rateOfInvestment =0.15;
                        }
                    }
                }              
            }
        );
    }
    //this methods responds to menuItem events 
    private void menuItemsActionListener() {
        for(int i=0;i<JMenuItemNames.length;i++)
            //adding action Listener to JMenuItems
            ((JMenuItem)myMenuItems.toArray()[i]).addActionListener
            (
                new ActionListener()
                {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        for(int i=0;i<JMenuItemNames.length;i++)
                            if(e.getSource()==((JMenuItem)myMenuItems.toArray()[i]))
                            {
                                if(i==0){WriteToFile();}
                                else if(i==1){System.exit(0);}
                                if(i==2){Calculate();}
                                if(i==3)
                                {
                                    buttonGroup1.clearSelection();
                                    for(int a=0;a<numberOfTextFields;a++)
                                        ((JTextField)myTextFields.toArray()[a]).setText("");
                                }
                            }
                    }
            private void Calculate()
            {
                String ClientName = ((JTextField)myTextFields.toArray()[0]).getText();
                double originalAmount = Double.parseDouble(((JTextField)myTextFields.toArray()[1]).getText());
                finalAmount = originalAmount*(Math.pow((1+rateOfInvestment),yearsInvested));
                JOptionPane.showMessageDialog(null, "INVESTMENT REPORT \n"+
                        "\nCUSTOMER NAME: "+ClientName+
                        "\nORIGINAL AMOUNT: R"+originalAmount+
                        "\nYEARS INVESTED: "+yearsInvested+
                        "\nFINAL AMOUNT: R"+new DecimalFormat("00.00").format(finalAmount));
            }
            //this method save the info to text file
            private void WriteToFile() 
            {
                Calculate();
                //adding the customer info to arrayList
                dataToFile.add("CUSTOMER NAME: "+((JTextField)myTextFields.toArray()[0]).getText());
                dataToFile.add("ORIGINAL AMOUNT: R"+((JTextField)myTextFields.toArray()[1]).getText());
                dataToFile.add("YEARS INVESTED: "+investmentPeriod);
                dataToFile.add("FINAL AMOUNT: R"+new DecimalFormat("00.00").format(finalAmount));
                
                try{
                    Files.write(Paths.get("src\\Files\\investmentReport.txt"), dataToFile);
                }catch(Exception IO){}
            }
                }
            );
    }
}