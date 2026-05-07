/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calc.pkg2;
import java.util.Scanner;
/**
 *
 * @author katle
 */
public class Calc2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        
        while(running){
        System.out.println("enter first number:");
        double  num1 = scanner.nextDouble();
        System.out.println("pick operator +,-,*,/ or q to quit");
        char operator = scanner.next().charAt(0);
        System.out.println("enter second number:");
        double num2 = scanner.nextDouble();
        
        if(operator == '/'&& num2 == 0){
        System.out.println("you cant divide by 0");
        break;
        }
        if(operator == 'q'){
           System .out.println("goodbye !!!!!");
            break;}
        if(operator != '+' && operator != '-'&& operator != '*' && operator != '/'){
        System.out.println("invalid operator");
        continue;
        }double result = 0;
         switch(operator){
         
             case'+': result = num1 + num2 ;
             break;
             case'-': result = num1 - num2 ;
             break;
             case'/': result = num1 / num2 ;
             break;
             case'*': result = num1 * num2 ;
             break;
             
             
         
         }
        System.out.println("your awnser is :"+result);
        System.out.println("we done ??press any button to continue or n to quit");
        char restart = scanner.next().charAt(0);
        
        if(restart == 'n'){System.out.println("thank you");
        break;
        }else{System.out.println("lets go again");}
       
        
        }
    }
    
}
