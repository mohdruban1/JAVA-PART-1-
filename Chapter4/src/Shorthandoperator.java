import java.util.Scanner;
public class Shorthandoperator {
    public static void main(String[] args) {
        Scanner input =  new Scanner(System.in);
        System.out.print("a1=");
        int a1=input.nextInt();
        System.out.print("a2=");
        int a2=input.nextInt();
        System.out.print("a3=");
        int a3=input.nextInt();
        System.out.print("a4=");
        int a4=input.nextInt();
        System.out.println( a1+=4);
        System.out.println(a2-=4);
        System.out.println(a3*=4);
        System.out.println(a4/=4);
        System.out.println(a4%=4);
    }
}
