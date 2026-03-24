package com.Adeeb.Day4.ifElse;

import java.util.Scanner;

public class PositiveNegativeZero {
    public static void main (String [] arg){

        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();

        if(a==0){
            System.out.println("The number is zero");
        } else if (a>0) {
            System.out.println("Positive Number");
        }else{
            System.out.println("The number is Negative");
        }

    }
}
