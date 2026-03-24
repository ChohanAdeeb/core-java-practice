package com.Adeeb.Day2.Arthmaticoprations;

import java.util.Scanner;

public class Multiplication {

    public static void main (String [] args){

        Scanner inputmultiplication = new Scanner(System.in);


        System.out.println("Enter First Number");
        int FirstNumber = inputmultiplication.nextInt();
        System.out.println("First Number is " + FirstNumber);

        System.out.println("Enter Second Number");
        int SecondNumber = inputmultiplication.nextInt();
        System.out.println("Second Number is " + SecondNumber);

        int Multipal = FirstNumber * SecondNumber ;

        System.out.println("Multiplication of two number is " + Multipal);




    }


}
