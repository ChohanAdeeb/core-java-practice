package com.Adeeb.Day4.ifElse;

import java.util.Scanner;

public class Username {
    public static void main(String [] arg){
        Scanner Sc = new Scanner(System.in);
        System.out.println("Plz enter user name :- ");
        String username = Sc.next();
        switch (username){
            case "Admin":
                System.out.println("Plz Enter Password :- ");
                String password = Sc.next();
                switch (password){
                    case "1234":System.out.println("Login successful ");break;
                    default:System.out.println("Password Invalid ");
                };break;
            default:System.out.println("Invalid Credential ");
        }


    }
}
