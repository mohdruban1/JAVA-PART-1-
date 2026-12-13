import java.util.Scanner;

public class BitwiseXOR23 {
    public static void main (String[] args) {
        Scanner input = new Scanner ( System.in );

        System.out.println("show case in bitwise XOR");

        System.out.print ("pls enter the first no:");
        int firstNumber = input.nextInt ();

        System.out.print ("pls enter the first no:");
        int secondNumber = input.nextInt ();

        int result = firstNumber ^ secondNumber;

        System.out.println ("result is :"+ result);
    }
}
