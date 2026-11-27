package DataStructurePractise.java.array.medium;

public class countprime {
    public static void main(String[] args) {
      int n=10;
      int count=0;
      for(int i=2;i<n;i++){
          if(isPrime(i)){
              count++;
          }
      }
        System.out.println(count);
    }
    static boolean isPrime(int n){
        if(n<2){
            return false;
        }
        for(int i=2;i*i<=n;i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
}
