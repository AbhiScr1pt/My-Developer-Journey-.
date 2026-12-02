
package day3datatypes;

import java.util.*;

public class floor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int A = sc.nextInt();
        int B = sc.nextInt();

        double result = (double) A / B;

        double floor = Math.floor(result);
        double ceil = Math.ceil(result);
        long round = Math.round(result);

        System.out.print("floor " + A + " / " + B + " = " + (int)floor + " ");
        System.out.print("ceil " + A + " / " + B + " = " + (int)ceil + " ");
        System.out.print("round " + A + " / " + B + " = " + round);
    }
}
