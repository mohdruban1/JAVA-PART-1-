import java.util.Scanner;

public class CompoundInterest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Compound interest calculator");

        System.out.print("pls enter your Principle Amount rs:");
        int principle = input.nextInt();

        System.out.print("pls enter your Rate:");
        float rate = input.nextFloat();

        System.out.print("pls Enter time:");
        float time = input.nextFloat();

        double comInt = principle*Math.pow((1+ rate/100),time);
        System.out.println("Your compount Interest is :" + comInt);
    }
}
