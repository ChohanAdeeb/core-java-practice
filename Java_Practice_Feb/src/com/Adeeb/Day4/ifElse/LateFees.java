package com.Adeeb.Day4.ifElse;

import java.util.Scanner;

public class LateFees {
    public static void main(String []args){

        Scanner sc =  new Scanner(System.in);

        int memberType = sc.nextInt();
        int daysLate = sc.nextInt();

        int rate = 0;

        switch (memberType){
            case 1 : rate=2 ; break;
            case 2 : rate=1 ; break;
            case 3 : rate=5 ; break;
            default: System.out.println("Invalid Type");
        }
        if(rate>0) {
            System.out.println("Library charges are " + daysLate * rate);
        }


    }
}
