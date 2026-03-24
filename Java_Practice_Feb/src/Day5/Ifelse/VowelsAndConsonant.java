package Day5.Ifelse;

import java.util.Scanner;

public class VowelsAndConsonant {
    public static void main(String [] args){
        Scanner sc= new Scanner(System.in);

        char word = sc.next().toLowerCase().charAt(0);



        if(word == 'a' || word=='e' || word=='i' || word=='o' || word=='u'){
            System.out.println( word + " is Vowels");
        }else {
            System.out.println( word + " is Consonant " );
        }




    }
}
