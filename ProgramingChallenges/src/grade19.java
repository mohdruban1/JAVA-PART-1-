import java.util.Scanner;

public class grade19 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("pls enter the DSA marks:");
        int DSA = input.nextInt();

        System.out.print("pls enter the DSTL marks:");
        int DSTL = input.nextInt();

        System.out.print("pls enter the MIV marks:");
        int MIV = input.nextInt();

        System.out.print("pls enter the COA marks:");
        int COA = input.nextInt();

        System.out.print("pls enter the TC marks:");
        int TC = input.nextInt();

        System.out.print("pls enter the CC marks:");
        int CC = input.nextInt();

        int totalNum = DSA + DSTL + MIV + COA + TC + CC;

        double Percentage = (1. * totalNum / 600) * 100;
        System.out.println("Peercentage is :" + Percentage + "%");

        if (Percentage >= 90) {
            System.out.println("A");
        } else if (Percentage >= 75) {
            System.out.println("B");
        } else if (Percentage >= 60) {
            System.out.println("C");
        } else if (Percentage >= 30) {
            System.out.println("D");
        } else if (Percentage <= 30)
            System.out.println("F");
    }
}
