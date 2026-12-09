package day4datatypes;

import java.util.*;

public class minmax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long a = sc.nextLong();
        long b = sc.nextLong();
        long c = sc.nextLong();
        long min, max;
        if (a <= b) {
            if (a <= c) {
                min = a;
            } else {
                min = c;
            }
        } else {
            if (b <= c) {
                min = b;
            } else {
                min = c;
            }
        }
        if (a >= b) {
            if (a >= c) {
                max = a;
            } else {
                max = c;
            }
        } else {
            if (b >= c) {
                max = b;
            } else {
                max = c;
            }
        }

        System.out.println(min + " " + max) ;
    }

}
