public class SumOfDiagnol50 {
    public static void main ( String[] args ) {
        System.out.println ( "welcome to 2D sum of Array" );
        int[][] numArr = ArrayUtility.input2DArray ( );

        long Sum = sum ( numArr );
        System.out.println ( "sum of these Diognal Array:" + Sum );
    }

    public static long sum ( int[][] numArr ) {
        long sum =0;
        long leftSum = sumOfLeftDiagnal ( numArr );
        long rightSum = sumOfRighttDiagnal ( numArr );
        sum = leftSum + rightSum;
        if ( numArr.length % 2 != 0 ) {
            int ind = numArr.length / 2;
            sum -= numArr[ ind ][ ind ];
        }
        return sum;
    }

    public static long sumOfLeftDiagnal ( int[][] numArr ) {
        long sum = 0;
        for ( int i = 0 ; i < numArr.length ; i++ ) {
            for ( int j = 0 ; j < numArr[ i ].length ; j++ ) {
                if(i==j)
                    sum += numArr[ i ][ j ];
            }
        }
        return sum;
    }

    public static long sumOfRighttDiagnal( int[][] numArr ) {
        long sum = 0;
        for ( int i = 0 ; i < numArr.length ; i++ )
            sum = sum+ numArr[i][numArr.length - i - 1];
        return sum;
    }
}
