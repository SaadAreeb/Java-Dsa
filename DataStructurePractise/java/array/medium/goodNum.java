package DataStructurePractise.java.array.medium;

public class goodNum {
    public static void main(String[] args) {
        long n=50;
        long ans=isgood(n);
        System.out.println(ans);
    }
    static long isgood(long n){

      long even =(n+1)/2;
      long odd=n/2;

      long epower=pow(5,even);
      long opower=pow(4,odd);



      return epower*opower;
    }
    static long pow(long n,long i){
        if(i==0){
            return 1;
        }
        return n*pow(n,i-1);
    }
}
