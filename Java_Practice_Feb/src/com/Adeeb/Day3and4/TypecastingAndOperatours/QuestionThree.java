package com.Adeeb.Day3and4.TypecastingAndOperatours;

import java.util.Scanner;

//Take three numbers from user, i.e. n1, n2 and n3.
//You have to print numbers taken by user as :
//In First Line : "Number 1 is " then n1.
//In Second Line : "Number 2 is " then n2.
//In Third Line : "Number 3 is " then n3.
//then In Fourth Line print "true", if atleast single condition is true from the following:
//Condition 1 : n1 < 50
//Condition 2 : n2 > n3
//Condition 3 : n1 == n3
//Otherwise print false.
//Note : This Question is based on learning of logical operators, try to solve this problem without "if-else".
public class QuestionThree {
    public static void main (String[] args){

        Scanner inputForNumber = new Scanner(System.in);

        int n1 = inputForNumber.nextInt();
        int n2 = inputForNumber.nextInt();
        int n3 = inputForNumber.nextInt();

        System.out.println("Number 1 is " + n1);
        System.out.println("Number 2 is " + n2);
        System.out.println("Number 3 is " + n3);
        System.out.println(n1 < 50 || n2 > n3 || n1 == n3);

    }
}
