package DataStructurePractise.java;

import java.util.Arrays;

public class HashString {
    static String Builder(String s){
        StringBuilder sb=new StringBuilder();
        StringBuilder ab=new StringBuilder();
        StringBuilder cb=new StringBuilder();

        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='#'){
                sb.append(s.charAt(i));
            }
        }
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)!='#'){
                ab.append(s.charAt(i));
            }
        }
        cb.append(sb);
        cb.append(ab);

        String ans=new String(cb);
        return ans;
    }

    static String GoodSpace(String s){ // same array
        char[]ch=s.toCharArray();
        int count=0;

        int letter=ch.length-1;

        for(int i=0;i<ch.length;i++){
            if(ch[i]=='#'){
                count++;
            }
        }
        for(int i=ch.length-1;i>=0;i--){
            if (ch[i] != '#') {
                ch[letter--]=ch[i];
            }
        }
        for(int i=0;i<count;i++){
            ch[i]='#';
        }
        String ans=new String(ch);

        return ans;

    }
    public static void main(String[] args) {
        String s="#Co#de###";

        //bekar space complexity
        System.out.println(Builder(s)+"Space O(n)");
        //achhi space
        System.out.println(GoodSpace(s)+"Space O(1)");
    }
}
