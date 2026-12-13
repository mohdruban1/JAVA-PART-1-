import java.sql.SQLOutput;
import java.util.Scanner;

public class Factorial30 {
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);
        int fac=1;
        System.out.print ( "pls enter the number:" );
        int num = input.nextInt ( );
        for ( int i = num; i >= 1; i-- ) {
            fac *= i;
        }
        System.out.println ("factorial is:"+fac);
    }
}
