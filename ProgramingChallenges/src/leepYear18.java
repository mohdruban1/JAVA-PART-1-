import java.util.Scanner;

public class leepYear18 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("pls enter the first number:");
        int year = input.nextInt();

        if (year%400==0 || (year%4==0 && year%100!=0)){
            System.out.println("Year is a leap year");
        }
        else{
            System.out.println("Year is a not leap year");
        }
    }
}
