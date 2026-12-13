import java.util.Scanner;

public class Temprature {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("welcome to temp convert");

        System.out.print("enter farenhieght degre:");
        float fah = input.nextFloat();

        float cel = ((fah -32)*5)/9;

        System.out.println("cel is :"+ cel);
    }
}

