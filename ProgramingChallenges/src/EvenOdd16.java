import java.util.Scanner;

public class EvenOdd16 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("pls enter the number:");
        int num = input.nextInt();

        if (num%2==0){
            System.out.println("Number is Even");
        }
        else {
            System.out.println("Number is Odd");
        }
    }
}
