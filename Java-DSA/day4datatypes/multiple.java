package day4datatypes;

import java.util.*;

public class multiple {
public static void main (String []args ){
    Scanner sc = new Scanner(System.in);
    long a = sc.nextLong();
    long b = sc.nextLong();
    if (a % b == 0 || b % a == 0){
        System.out.println("multiples");
    }

else{
    System.out.println("not multiples");
}
}
}