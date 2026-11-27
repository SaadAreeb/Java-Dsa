package delloite;
import java.util.*;

//Arnab has given me a challenge. I have to calculate the number of numbers
// which are less than a certain value n, and have exactly k set bits in its
// binary form. As you are a Prepster like me, help me write a code that will
// take input for n and k and give the expected output.

public class kSetBit {
    public static void main(String[] args) {
        int n=7;
        int k=2;
        int count=0;

        for(int i=1;i<n;i++){
            int mcount=0;
            String binary=Integer.toBinaryString(i);

            for(int j=0;j<binary.length();j++){
                if(binary.charAt(j)=='1'){
                    mcount++;
                }
                }
            if(mcount==k){
                count++;
            }
        }
        System.out.println(count);
        System.out.println(bit(n,k));
    }

    // using bitwise
    static int bit(int n,int k){
        if(n==0) return 0;
        int count=0;
        for(int i = 1; i < n; i++) {
            int num=i;
            int mcount=0;

            while (num > 0) {
                if ((num & 1) == 1) {
                    mcount++;
                }
                num = num >> 1;
                if (mcount == k) {
                    count++;
                }
            }
        }
        return count;
    }
}
