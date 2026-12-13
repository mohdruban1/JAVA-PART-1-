public class palindrome46 {
    public static void main ( String[] args ) {
        System.out.println ("Welcome to palindrome calculator" );

        int[] myArr = ArrayUtility.inputArray ();

        boolean isPalindrome =  isPalindrome( myArr );

        if ( isPalindrome ) {
            System.out.println (" Number is palindrome" );
        } else
            System.out.println (" Number is not palindrome" );

    }
    public static boolean isPalindrome(int[] myArr){
        for ( int i=0; i<myArr.length; i++ ){
            if ( myArr[i] != myArr[ myArr.length-1-i ] )
                return false;
        }
        return true;
    }
}
