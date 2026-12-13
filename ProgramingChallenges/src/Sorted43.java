public class Sorted43 {
    public static void main ( String[] args ) {
        System.out.println ("Welcome to Array Sorting Check post " );
        int[] myArr = ArrayUtility.inputArray ();
        boolean increase =isIncreasing ( myArr );
        boolean decrease = isDicreasing ( (myArr) );
    if ( increase )
        System.out.println ("number is sorted in increasing order " );
    if ( decrease )
        System.out.println ("number is sorted in diccreasing order " );
    else
        System.out.println ("number is not sorted" );
    }
    public static boolean isIncreasing(int[] myArr){
        for ( int i=1; i<myArr.length; i++ ){
            if ( myArr[i]< myArr[i-1])
                return false;
        }
        return true;
    }
    public static boolean isDicreasing(int[] myArr){
        for ( int i=1; i<myArr.length; i++ ){
            if ( myArr[i]> myArr[i-1])
                return false;
        }
        return true;
    }

}
