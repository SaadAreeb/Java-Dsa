package delloite.programming;

import java.util.Arrays;
import java.util.HashSet;

public class removeREf {
    public static void main(String[] args) {
        String s="Programming";
        String ref="grm";

        StringBuilder sb=new StringBuilder();

        HashSet<Character>set=new HashSet<>();

        for(int i=0;i<ref.length();i++){
            set.add(ref.charAt(i));
        }
        for(int i=0;i<s.length();i++){
            if(!set.contains(s.charAt(i))){
                sb.append(s.charAt(i));
            }
        }
        System.out.println(sb);
    }
}
