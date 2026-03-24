package Day5.Ifelse;

import java.util.Scanner;

public class Divisible {
    public static void main (String [] arg){

        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();

        if(num % 3 == 0 && num%5==0 ){
            System.out.println( num + " is divisable by 3 and 5 ");
        }

    }
}
