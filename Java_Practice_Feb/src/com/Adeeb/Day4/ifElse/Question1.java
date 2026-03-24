package com.Adeeb.Day4.ifElse;

public class Question1 {
    public static void main(String[]arg){
        int marks = 25;

        if(marks >= 90 ){
            System.out.println("Grade A");
        }else if (marks >= 75){
            System.out.println("Grade B");
        }else if (marks >= 60){
            System.out.println("Grade c");
        }else if(marks >= 35){
            System.out.println("Average");
        }else{
            System.out.println("fail");
        }


    }
}
