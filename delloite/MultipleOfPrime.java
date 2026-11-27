package delloite;

//Problem Statement 2: Alice is given two integers, ( P ) and ( N ),
// where ( P ) is a prime number. She needs to find the smallest number
// ( X ) that is a multiple of both ( P ) and ( N ).

import java.util.HashSet;

public class MultipleOfPrime {
    public static void main(String[] args) {
        int p=2;
        int n=5;

        long great=gcd(p,n);
        System.out.println((p*n)/great);
    }
    static long gcd(int p,int n){
        while(n!=0){
            int temp=n;
            n=p%n;
            p=temp;
        }
        return p;
    }
}
