package day3datatypes;

import java.util.Scanner;

public class area {
    public static void main (String[]args){
     Scanner sc = new Scanner (System.in);
        double R = sc.nextDouble ();
        // double pi = Math.PI;
        double Ans = Math.PI*R*R;
     System.out.printf("%.9f", Ans);
    }
    
}
