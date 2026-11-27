package DataStructurePractise.java.Math;

public class TrailingZero {
    public static void main(String[] args) {
        int n=5;
        int fact=0;
        int temp=n;

        while(n!=0){
            fact=temp*temp-1;
            n--;
        }
        System.out.println(fact);
    }
}
