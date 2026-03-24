package com.Adeeb.Day2.Arthmaticoprations;

import java.util.Scanner;

public class Addition {
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);
        
        System.out.println("Enter First Number");
        int FirstNumber = input.nextInt();
        System.out.println("First Number is " + FirstNumber);

        System.out.println("Enter Second Number");
        int SecondNumber = input.nextInt();
        System.out.println("Second Number is " + SecondNumber);

        int Sum = FirstNumber + SecondNumber ;

        System.out.println("The Sum of the Number is " + Sum );

        


    }
}
