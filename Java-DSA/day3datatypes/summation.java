package day3datatypes;
import java.util.*;

public class summation {
    public static void main (String[]args){
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong ();
        long m = sc.nextLong();
        // int end = n%10 ; 
        // int end = m%10 ; 
        long sum = n%10+m%10;
        System.out.println(sum);



    }

    
}
