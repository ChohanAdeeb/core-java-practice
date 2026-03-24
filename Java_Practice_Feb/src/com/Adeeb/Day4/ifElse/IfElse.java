package com.Adeeb.Day4.ifElse;

public class IfElse {
    public static void main (String [] arg){
        int age = 17;
        if (age >= 18){
            System.out.println("you can vote");
        }else{
            System.out.println("Not allowed to vote");
        }

        if (age%2==0){
            System.out.println("even");
        }else{
            System.out.println("Odd");
        }
    }
}
