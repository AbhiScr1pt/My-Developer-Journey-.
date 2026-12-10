package day5datatypes;
import java.util.*;

public class charr {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        char x = sc.next().charAt(0);
        char result = (char) (x-32);
        char resultt = (char) (x+32);
        if (x>='a' && x<='z') {
            System.out.println(result );
            
        }
        else if (x >= 'A' && x<= 'Z') {
            System.out.println(resultt);
            
        }
}

    }
    

