import java.util.Scanner;

public class SumofDigit31 {
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);
        int q,sum=0;
        System.out.print("pls enter the number:");
        int num = input.nextInt();
        for ( int i=num; i>0; i=i/10  ){
            q=i%10;
            sum=sum+q;
        }
        System.out.println ("sum o all digit input number:"+sum );
    }
}
