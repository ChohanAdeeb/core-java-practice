package com.Adeeb.Day2.Arthmaticoprations;

import java.util.Scanner;

public class AgeIdentifier {
    public static void main(String [] args){
        Scanner inputforage = new Scanner(System.in);
        System.out.println("Enter Age ");
        int Age = inputforage.nextInt();
        if(Age<18){
            System.out.println("Child");
        } else if (Age >= 18 && Age<=60) {
            System.out.println("Adult");
        }else {
            System.out.println("Senior");
        }
    }
}
