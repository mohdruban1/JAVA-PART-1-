import java.util.Scanner;

public class FloatMultiplication {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.print("Enter first Floating Number:");
        double firstNum = input.nextDouble();
        System.out.print("Enter second Floating Number:");
        double secondNum= input.nextDouble();

        double Mul=firstNum*secondNum;

        System.out.println("result is :" + Mul);
    }
}
