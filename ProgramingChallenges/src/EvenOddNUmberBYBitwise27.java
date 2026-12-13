import java.util.Scanner;

public class EvenOddNUmberBYBitwise27 {
    public static void main (String[] args) {
        Scanner input = new Scanner ( System.in );

        System.out.println ("Check even odd no");

        System.out.print ("pls enter the first no:");
        int num = input.nextInt ();

        if ((num&1)==1){
            System.out.println ("number is ODD");
        }
        else {
            System.out.println ("number is even");
        }
    }
}
