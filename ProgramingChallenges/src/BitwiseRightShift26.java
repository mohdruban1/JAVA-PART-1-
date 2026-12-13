import java.util.Scanner;

public class BitwiseRightShift26 {
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("show case in bitwise complement");

        System.out.print("pls enter the first no:");
        int firstNumber = input.nextInt();

        int result = firstNumber >> 3;

        System.out.println("result is :" + result);
    }
}
