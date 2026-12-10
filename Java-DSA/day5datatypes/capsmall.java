package day5datatypes;
import java.util.*;

public class capsmall {
    public static void main (String[]args) {
        Scanner sc = new Scanner(System.in);
        char x = sc.next().charAt(0);

        if (x >= '0' && x <= '9') {
            System.out.println("IS DIGIT");
        }
        else if(x >= 'A' && x <= 'Z')
        {
            System.out.println("ALPHA");
            System.out.println("IS CAPITAL");
}
        
        else if (x >= 'a' && x<= 'z') {
            System.out.println("ALPHA");
            System.out.println("IS SMALL");
        }
            

        
    }
    
}
