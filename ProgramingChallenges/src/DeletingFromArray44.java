import java.util.Scanner;

public class DeletingFromArray44 {
    public static void main ( String[] args ) {
        Scanner input = new Scanner ( System.in );

        int[] myArr = ArrayUtility.inputArray ();

        System.out.print ("enter deleted number:" );
        int numToDelete = input.nextInt ();

        int[] newArr =deleteNumber(myArr,numToDelete);
        System.out.println ("heer is my new Array" );
        ArrayUtility.displayArray ( newArr );
    }
    public static int[] deleteNumber(int[] myarr,int numToDeleted){
        int occ = OccurancesArray41.noofOccurance ( myarr,numToDeleted );
        if ( occ ==0 ){
            return myarr;
        }
        int newSize = myarr.length -occ;
        int[] newArr = new int[newSize];

        int j=0;
        for ( int i=0; i<myarr.length; i++ ){
            if ( myarr[i]!=numToDeleted ) {
                newArr[ j ] = myarr[ i ];
                j++;
            }
        }
        return newArr;
    }
}
