import java.util.Scanner;

public class SimpleIntrest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Welcome to Intrest calculator");

        System.out.print("pls enter your Principle Amount rs:");
        int principle = input.nextInt();

        System.out.print("pls enter your Rate:");
        int rate = input.nextInt();

        System.out.print("pls Enter time:");
        int time = input.nextInt();

        double simpleInterest = (principle*rate*time)/100;
        System.out.println("Simple Interest :" + simpleInterest);

    }
}
