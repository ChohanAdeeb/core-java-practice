package com.Adeeb.Day3and4.TypecastingAndOperatours;

import java.util.Scanner;

//Take three numbers from the user, i.e. n1, n2 and n3.
//
//Now your target is Print the output in the following ways:
//In the first line:  print "Number 1 is " then n1
//In the second line: print "Number 2 is " then n2
//In the third line:  print "Number 3 is " then n3
//In the fourth line: print "(n1 < n2) condition is " then print boolean result of (n1 < n2).
//In the fifth line:  print "(n2 == n3) condition is " then print boolean result of (n2 == n3).
//In the sixth line:  print "(n1 < n2) && (n2 == n3) condition is " then print boolean result of (n1 < n2) && (n2 == n3).
public class QuestionTwo {
    public static void main(String[] args){
        Scanner inputForNumber = new Scanner(System.in);

        int n1 = inputForNumber.nextInt();
        int n2 = inputForNumber.nextInt();
        int n3 = inputForNumber.nextInt();

        System.out.println("Number 1 is " + n1);
        System.out.println("Number 2 is " + n2);
        System.out.println("Number 3 is " + n3);

        boolean bN1 = (n1 < n2);
        boolean bN2 = (n2 == n3);
        boolean bN3 = (n1 < n2) && (n2 == n3) ;


        System.out.println("(n1 > n2) condition is " + bN1);
        System.out.println("(n2 == n3) condition is " + bN2);
        System.out.println("(n1 < n2) && (n2 == n3) condition is " + bN3);

    }
}
