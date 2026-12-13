import java.sql.SQLOutput;
import java.util.Scanner;

public class LCM32 {
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println ("welcome to lcm" );
        System.out.print("pls enter the number:");
        int first = input.nextInt();

        System.out.print("pls enter the number:");
        int second = input.nextInt();

        int lcm =lcm1 ( first ,second );

        System.out.println ("lcm is: "+lcm );

    }
    public static int lcm1(int first ,int second){
        int i=1;
        while (true){
            int factor= first*i;
            if(factor%second == 0) {
                return factor;
            }
            i++;
        }
    }
//    second method
//    public static int lcm2(int first ,int second){
//        int i=1;
//        while (i<=second){
//            int factor= first*i;
//            if(factor%second == 0) {
//                return factor;
//            }
//            i++;
//        }
//        return 0;
//    }
}
