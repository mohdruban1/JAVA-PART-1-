import java.util.Scanner;

public class SumofOdd29 {
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("pls enter the  Size:");
        int Size = input.nextInt();
        int sum=0;
        for (int num =1; num<=Size; num++) {
            if (num % 2 != 0) {
                sum = sum + num;
            }
        }
        System.out.println ("Sumof odd number is:"+sum);
    }
}
