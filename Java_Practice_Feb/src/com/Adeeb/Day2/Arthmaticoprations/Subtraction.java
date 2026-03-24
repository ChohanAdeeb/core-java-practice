package com.Adeeb.Day2.Arthmaticoprations;

import java.util.Scanner;

public class Subtraction {
    public static void main(String[] args){
        Scanner inputforsubtraction = new Scanner(System.in);

        System.out.println("Enter First Number");
        int FirstNumber = inputforsubtraction.nextInt();
        System.out.println("First Number is " + FirstNumber);

        System.out.println("Enter Second Number");
        int SecondNumber = inputforsubtraction.nextInt();
        System.out.println("First Number is " + SecondNumber);

        int Substraction  = FirstNumber - SecondNumber ;

        System.out.println("The substraction of Two Number are " + Substraction);

    }
}
