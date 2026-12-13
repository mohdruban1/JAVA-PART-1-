import java.util.Scanner;

public class Search2dArray {
    public static void main ( String[] args ) {
        Scanner input = new Scanner ( System.in );
        System.out.println ("welcome to 2D search" );
        int[][] numArr = ArrayUtility.input2DArray ();
        System.out.println (" nbow be Enter the number you waant to Search" );
        int num = input.nextInt ();

        boolean isFound = search ( numArr,num );

        if ( isFound )
            System.out.println ("your number is found" );
        else
            System.out.println ("your number is not  found" );
    }
    public static  boolean search(int[][] numArr ,int num){
        for ( int i = 0; i < numArr.length; i++ ) {
            for ( int j=0; j<numArr[i].length; j++ ) {
             if ( numArr[i][j] ==num )
                 return true;
            }
        }
        return false;
    }
}
