package com.Adeeb.Day4.ifElse;

import java.util.Scanner;

public class TrafficLight {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int input = sc.nextInt();

        switch (input){
            case 1 : System.out.println("Stop");
            case 2 : System.out.println("Wait");break;
            case 3 : System.out.println("GO");break;
            default: System.out.println("Invalid input");
        }




    }
}
