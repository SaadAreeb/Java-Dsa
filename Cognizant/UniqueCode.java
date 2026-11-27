package Cognizant;

import java.util.Arrays;
import java.util.HashSet;

public class UniqueCode {
    public static void main(String[] args) {
        String s="ABCZABCADDAC";
        int n=12;

        HashSet<String>set=new HashSet<>();

        for(int i=0;i<s.length();i+=3){
          char [] ch=s.substring(i,Math.min(i+3,s.length())).toCharArray();
            Arrays.sort(ch);
          set.add(new String(ch));
        }
        System.out.println(set.size());
    }
}
