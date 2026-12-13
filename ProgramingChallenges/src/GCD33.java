import java.util.Scanner;

public class GCD33 {
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println ("welcome to lcm" );
        System.out.print("pls enter the number:");
        int first = input.nextInt();

        System.out.print("pls enter the number:");
        int second = input.nextInt();

        int gcd =gcd ( first ,second );

        System.out.println ("gcd is: "+gcd );
    }
    public static int gcd(int first, int second){
        int i=2,gcd=1;
        int least = least ( first,second  );
        while (i<=least){
            if(first%i==0 && second%i==0){
                gcd=i;
            }
            i++;
        }
        return gcd;
    }
    public static int least(int num1,int num2){
        if(num1<num2){
            return num1;
        }
        else {
            return num2;
        }
    }
}
