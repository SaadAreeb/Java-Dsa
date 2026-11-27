package DataStructurePractise.java.Math;

import java.util.Arrays;

public class Pallindromenumber {
    public static void main(String[] args) {
        int x=121;
       // System.out.println(isPallindrome(x));
        System.out.println(BYrev(x));

    }
    static boolean isPallindrome(int x){

        String s= Integer.toString(x);
        char[]ch=s.toCharArray();
        int start=0;
        int end= ch.length-1;
        while(start<end){
            if(ch[start]!=ch[end]){
                return false;
            }
            start++;
            end--;
        }
        return true;
    }

    static boolean BYrev(int x){
        if(x<0){
            return false;
        }
        int rev=0;
        while(x>0){
            int temp=x%10;
            rev=rev*10+temp;
            x=x/10;
        }
        if(x==rev){
            return true;
        }
        else return false;
    }

}
