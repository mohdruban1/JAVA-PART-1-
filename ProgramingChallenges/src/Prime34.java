import java.util.Scanner;

public class Prime34 {
    public static void main (String[] args) {
        Scanner input = new Scanner ( System.in );
        System.out.print ( "pls enter the Size:" );
        int Size = input.nextInt ( );
        int count = 0;
        for ( int i = 1; i <= Size; i++ ) {
            for ( int n = 2; n <= i; n++ ) {
                if ( i % n == 0 ) {
                    count++;
                }
            }
            if ( count == 1 ) {
                System.out.println ( "prime number:" + i);
            }
            count=0;
        }
    }
}
