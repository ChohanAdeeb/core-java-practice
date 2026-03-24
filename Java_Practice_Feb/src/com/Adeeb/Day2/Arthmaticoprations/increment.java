package com.Adeeb.Day2.Arthmaticoprations;

public class increment {
    public static void main(String[] args){
        int a = 10;
        int b = 20;
        int c = a++ + ++b - --a + b--;
        System.out.println(c);
//        10+21-10+21= 32-10+21= 22+21=43
        int x = 5;
        System.out.println(x++ + ++x);

    }
}
