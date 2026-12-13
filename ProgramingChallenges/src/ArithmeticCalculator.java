import java.util.Scanner;

public class ArithmeticCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Pls Enter the first no:");
        int FirstNum=input.nextInt();
        System.out.print("Pls Enter the Second no:");
        int SecondNum= input.nextInt();

        int Add= FirstNum+SecondNum;
        int Sub=FirstNum-SecondNum;
        int Mul=FirstNum*SecondNum;
        int Div=FirstNum/SecondNum;
        int Mod=FirstNum%SecondNum;

        System.out.println("Addition is:"+Add);
        System.out.println("Subtraction is:"+Sub);
        System.out.println("Multiplication is :"+ Mul);
        System.out.println("Division is :"+ Div);
        System.out.println("Mod is:"+ Mod);

    }
}
