package com.Adeeb.Day4.ifElse;

import java.util.Scanner;

public class Coffeemachine {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String coffee = sc.next();
        coffee = coffee.toLowerCase();

        switch (coffee){
            case "latte" : System.out.println("Coffee + latte +etc ");break;
            case "espresso" : System.out.println("Coffee + Espresso +etc ");break;
            case "cappuccino" : System.out.println("Coffee + Cappuccino +etc ");break;
            case "mocha" : System.out.println("Coffee + Mocha +etc ");break;
            default:System.out.println("This is coffee machine ");
        }
    }
}
