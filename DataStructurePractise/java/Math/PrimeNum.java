package DataStructurePractise.java.Math;

public class PrimeNum {
    public static void main(String[] args) {
        int x=10;
        System.out.println(isprime(x));

    }
    static int isprime(int x){
        if(x<=2){
            return 0;
        }

        boolean[]prime=new boolean[x];

        for(int i=2;i<x;i++){
            prime[i]=true;
        }
        for(int i=2;i*i<x;i++){
            if(prime[i]){
                for(int j=i*i;j<x;j+=i){
                    prime[j]=false;
                }
            }
        }
        int count =0;
        for(int i=2;i<x;i++){
            if(prime[i]){
                count++;
            }
        }
return count;
    }
}
