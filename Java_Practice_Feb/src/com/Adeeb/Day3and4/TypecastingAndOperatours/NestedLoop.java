package com.Adeeb.Day3and4.TypecastingAndOperatours;

import java.util.Scanner;

//Now, let's see if you can take this "Messy" logic and rewrite it like a developer at a top tech company. This scenario is perfect for a Pharmacy Student because it involves Safety and Compliance.
//
//The Scenario: A patient wants to buy a "Scheduled Drug" (a very strong medicine).
//The 5 Conditions:
//hasPrescription must be true.
//isMedicineInStock must be true.
//patientAge must be 18 or older.
//EITHER the patientHasCash is true OR insuranceApproved is true.
//pharmacistAuthorized must be true.
//Your Task:
//Write this in the "Pro Way" by:
//Breaking the logic into 3 Boolean variables first (e.g., isLegal, isAvailable, canPay).
//Then, create one final boolean readyToSell that combines those three.
//Do not use an if-else, just print the readyToSell variable.
public class NestedLoop {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        boolean hasPrescription = sc.nextBoolean();
        boolean isMedicineInStock = sc.nextBoolean();
        boolean pharmacistAuthorized = sc.nextBoolean();
        boolean CanGive = (hasPrescription && isMedicineInStock ) && pharmacistAuthorized ;

        int PatientAeg = sc.nextInt();
        boolean patientHasCash = sc.nextBoolean();
        boolean insuranceApproved = sc.nextBoolean();

        boolean isLegal = PatientAeg >= 18;

        boolean isAvilable = hasPrescription && isMedicineInStock && pharmacistAuthorized;
        
        boolean canPay = patientHasCash || insuranceApproved;
    }
}
