import java.util.Scanner;

public class Perimeter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println(" Enter Four side:");
        double SideA = input.nextDouble();
        double SideB = input.nextDouble();
        double SideC = input.nextDouble();
        double SideD = input.nextDouble();

        double result= SideA+SideB+SideC+SideD;

        System.out.println("Perimeter of rectangle is:" + result + "cm");
    }
}
