import  java.util.Scanner;
public class Swap {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.print("PLS Enter the first number:");
        int firstNum=input.nextInt();
        System.out.println("PLS Enter the Second number:");
        int SecondNum= input.nextInt();
        int temp;
        temp=firstNum;
        firstNum=SecondNum;
        SecondNum=temp;
        System.out.println("FirstNumber:"+firstNum);
        System.out.println("SecondNum:"+SecondNum);
    }
}
