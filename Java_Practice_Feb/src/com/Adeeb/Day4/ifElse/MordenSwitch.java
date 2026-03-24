package com.Adeeb.Day4.ifElse;

import java.util.Scanner;

public class MordenSwitch {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);

        String day = sc.next();
        day = day.toLowerCase();
        int age  = sc.nextInt();
        assert age > 18 : "Underage person detected!";
        switch (day){
            case "monday","tuesday","wednesday" -> System.out.println("Week Days");
            case "thursday","friday" -> System.out.println("Almost Weekend");
            case "saturday","sunday" -> System.out.println("WeekEnd");
            default -> System.out.println("Invalid day ");




        }
    }
}
