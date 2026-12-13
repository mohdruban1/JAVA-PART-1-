public class Main {
    public static void main(String[] args) {
      int[] a={1,1};
      int s=0;
      for(int i=0; i<a.length; i++){
        s=a[i]^s;
      }
      System.out.println(s);
    }
}