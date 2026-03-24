package com.Adeeb.Day2.Arthmaticoprations;

import java.util.Scanner;

public class Division {
    public static void main(String [] args){

        Scanner input_for_division = new Scanner(System.in);

        System.out.println("Enter First Number");
        int firstNumber = input_for_division.nextInt();
        System.out.println("First number is "+ firstNumber);

        System.out.println("Enter Second Number");
        int SecondNumber = input_for_division.nextInt();
        System.out.println("Second number is "+ SecondNumber);

//        int DivisionNum = firstNumber / SecondNumber;

        if(SecondNumber != 0 ){
            System.out.println("Division is " + firstNumber / SecondNumber );
        }else {
            System.out.println("Cannot divide because of zero ");
        }
    }
}
