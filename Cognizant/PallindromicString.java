package Cognizant;

import java.util.*;

public class PallindromicString {

    static int count = 0;

    static boolean isPallindrome(String s){
        int left=0;
        int right=s.length()-1;

        while(left<right){
            if(s.charAt(left)!=s.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    static void genrate(int index,StringBuilder sb){
        if(index==sb.length()){
            if(isPallindrome(sb.toString())){
                count++;
            }
            return;
        }

        if(sb.charAt(index)!='?'){
            genrate(index+1,sb);
        }
        else{
            for(char c='a';c<='z';c++){
                //for replacing ?
                sb.setCharAt(index,c);

                //recursive call
                genrate(index+1,sb);

                //backtrack
                sb.setCharAt(index, '?');
            }
        }
    }

    public static void main(String[] args) {
       String s="ca?d";
       int M=3;
       StringBuilder sb=new StringBuilder(s);

       genrate(0,sb);
       int mod=count%M;

        System.out.println(mod);
    }
}
