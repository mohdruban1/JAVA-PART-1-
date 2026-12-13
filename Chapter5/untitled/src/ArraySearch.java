import java.util.Scanner;

public class ArraySearch {
    public static void main (String[] args) {
        Scanner input = new Scanner ( System.in );
        int[] my_Arr={3,43,5,87,98,34,23,57};
        System.out.print("enter search element:" );
        int search = input.nextInt();

        boolean isFound = isFound ( my_Arr,search );
        if ( isFound ){
            System.out.println ("number  is found" );
        }
        else
            System.out.println ("number is not found" );
    }
    public static boolean isFound(int[] arr,int num){
        int index =0;
        while (index<arr.length) {
            if ( arr[index] == num )
                return true;
        index++;
        }
        return false;
    }
}
