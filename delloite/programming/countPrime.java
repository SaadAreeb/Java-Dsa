package delloite.programming;

public class countPrime {
    public static void main(String[] args) {
        int n=23;

        for(int i=2;i*i<=n;i++){
            while(n%i==0){
                System.out.println(i);
                n=n/i;
            }
        }
        if(n>1){
            System.out.println(n);
        }
    }
}
