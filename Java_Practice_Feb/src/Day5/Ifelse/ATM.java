package Day5.Ifelse;

import java.util.Scanner;

public class ATM {
    public static void main(String [] arg){
        Scanner sc = new Scanner(System.in);
        int balance = 10000;
        int amount = sc.nextInt();

        if(amount > balance){
            System.out.println("Insufficient");
        }else {
          balance = balance - amount ;
            System.out.println( amount + " Successfully withdraw ");
            System.out.println( balance + " Is balance amount  ");

        }




    }
}
