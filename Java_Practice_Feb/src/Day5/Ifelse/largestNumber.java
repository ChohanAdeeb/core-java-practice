package Day5.Ifelse;

import java.util.Scanner;

public class largestNumber {
    public static void main(String []arg) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if (a > b && a > c) {
            System.out.println(a + " is Largest number");
        } else if (b > c) {
            System.out.println(b + " is Largest number");
        }else{
            System.out.println(c + " is Largest number");
        }

    }



}
