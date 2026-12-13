public class Reverse_45 {

        public static void main ( String[] args ) {

            System.out.println ("welcome to  Array reverse" );
            int[] myArr = ArrayUtility.inputArray ();
            reverse(myArr);
            System.out.println ("your reverse array is" );
            ArrayUtility.displayArray ( myArr );
        }

        //    function to reverse n array
        public static void reverse(int[] myArr){

            for ( int i=0; i<myArr.length/2; i++ ){
                int swap = myArr[i];
                myArr[i] = myArr[(myArr.length-1) -i];
                myArr[(myArr.length-1) -i] = swap;
            }

        }
    }

