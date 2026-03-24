package com.Adeeb.Day4.ifElse;

import java.util.Scanner;

public class leapYear {
    public static void main(String[] arg){
        Scanner sc = new Scanner(System.in);

        int year = sc.nextInt();

        if((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)){
            System.out.println("Its a Leap Year");
        } else  {
            System.out.println("It not a leap year");
        }


    }
}
