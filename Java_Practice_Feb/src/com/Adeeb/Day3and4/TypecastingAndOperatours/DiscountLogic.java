package com.Adeeb.Day3and4.TypecastingAndOperatours;

public class DiscountLogic {
    public static void main (String [] args){


        int price = 105;
        int discount = 110;//percent10

        double discountAmount = price * (discount/100.0);

        if(discountAmount > 100){
            System.out.println("Invalid discount");
        }else{
            double finalPrice = price-discountAmount;
            System.out.println(finalPrice);
        }





    }
}
