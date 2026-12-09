/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculator.v.pkg2.pkg0;

import javax.swing.*;     
import java.awt.*;         
import java.awt.event.*;   

public class CalculatorV20 {
     public CalculatorV20(){
         
         final double[] firstNum = {0};
         final String[] currentOperator = {""};
         final boolean[] isOperatorClicked = {false};

         JFrame frame = new JFrame("calculator v2.0");
         JPanel panel = new JPanel();
         JTextField display = new JTextField("0");
         frame.setSize(300, 400);
         frame.setLayout(new BorderLayout(10, 10));
         frame.add(panel);
         frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
         display.setEditable(false);
         display.setLocation(200,150);
         frame.add(display, BorderLayout.NORTH);
         panel.setLayout(new GridLayout(4, 4, 5, 5));
         frame.add(panel, BorderLayout.CENTER);
         display.setFont(new Font("Arial", Font.BOLD, 24));
         panel.setBackground(Color.black);
         display.setBackground(Color.green);
         String[] buttons = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "AC", "0", "=", "+"
         };

         
    
         ActionListener buttonListener = new ActionListener() {
             @Override
             public void actionPerformed(ActionEvent e) {
                 String command = e.getActionCommand();
                    
                 if (command.equals("AC")) {
                     display.setText("0");
                     firstNum[0] = 0;
                     currentOperator[0] = "";
                 } 
                 else if (command.equals("+") || command.equals("-") || command.equals("*") || command.equals("/")) {
                     firstNum[0] = Double.parseDouble(display.getText());
                     currentOperator[0] = command;
                     isOperatorClicked[0] = true; 
                 } 
                 else if (command.equals("=")) {
                     double num2 = Double.parseDouble(display.getText());
                     double result = 0;

                     switch (currentOperator[0]) {
                         case "+": result = firstNum[0] + num2; break;
                         case "-": result = firstNum[0] - num2; break;
                         case "*": result = firstNum[0] * num2; break;
                         case "/": 
                             if (num2 == 0) {
                                 display.setText("Error:u cant divide by 0");
                                 return;
                             }
                             result = firstNum[0] / num2; 
                             break;
                     }
                     
                     display.setText(String.valueOf(result));
                     isOperatorClicked[0] = true; 
                 } 
                 else {
                     if (display.getText().equals("0") || isOperatorClicked[0]) {
                         display.setText(command);
                         isOperatorClicked[0] = false;
                     } else {
                         display.setText(display.getText() + command);
                     }
                 } 
             } 
         }; 

         for (String text : buttons) {
             JButton button = new JButton(text);
             button.addActionListener(buttonListener); 
             panel.add(button);
         }
         frame.validate();
         frame.setLocationRelativeTo(null); 
         frame.setVisible(true);
         frame.setBackground(Color.blue);
        frame.setResizable(false);
     }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        CalculatorV20 calculator = new CalculatorV20();
    }
}


    

