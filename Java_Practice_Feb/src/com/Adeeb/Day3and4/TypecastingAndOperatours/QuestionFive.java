package com.Adeeb.Day3and4.TypecastingAndOperatours;

import java.util.Scanner;

public class QuestionFive {
    public static void main (String[] args){

        Scanner inputForNumber = new Scanner(System.in);

        int n1 = inputForNumber.nextInt();
        int n2 = inputForNumber.nextInt();
        int n3 = inputForNumber.nextInt();

        int lastNum = (n1+n2) % n3;
        
        System.out.println(lastNum);
    }
}
