package com.Adeeb.Day4.ifElse;

import java.util.Scanner;

public class CalculatorSwitch {
    public static void main (String [] arg){

        Scanner sc =  new Scanner(System.in);

        int num1 = sc.nextInt();
        int num2 = sc.nextInt();

        char operator = sc.next().charAt(0);

        switch (operator){
            case '+': System.out.println(num1 + num2);break;
            case '-': System.out.println(num1 - num2);break;
            case '/': if(num2==0){
                System.out.println("Cannot divide due to 2nd number is Zero ");
            }else{
                System.out.println((double) num1/num2);
            };break;
            case '*': System.out.println(num1 * num2);break;
            case '%':if(num2==0){
                System.out.println("Cannot Execute due to 2nd number is Zero ");
            }else{
                System.out.println((num1%num2));
            };break;
            default:System.out.println("Invalid Chareter");
        }
    }
}
