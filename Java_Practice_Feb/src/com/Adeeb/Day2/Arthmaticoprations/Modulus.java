package com.Adeeb.Day2.Arthmaticoprations;

import java.util.Scanner;

public class Modulus {
    public static void main(String [] args){

        Scanner inputformodulus = new Scanner(System.in);

        System.out.println("Enter First number");
        int FirstNumber = inputformodulus.nextInt();
        System.out.println("First Number is " + FirstNumber);

        System.out.println("Enter Second Number");
        int SecondNumber = inputformodulus.nextInt();
        System.out.println("Second Number is " + SecondNumber);

        int Modulus = FirstNumber % SecondNumber;
        System.out.println("Modulus is " + Modulus);



    }
}
