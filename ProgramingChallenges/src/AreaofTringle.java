import java.util.Scanner;

public class AreaofTringle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Area calculator");

        System.out.print("Enter the Base in cm:");
        double base = input.nextDouble();

        System.out.print("Enter the Hieght: is cm:");
        double hieght = input.nextDouble();

        double result = (base*hieght)/2;

        System.out.println("Area of Tringle is:"+ result + "cm");
    }
}
