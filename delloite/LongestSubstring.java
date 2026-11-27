package delloite;

import java.util.HashMap;
import java.util.HashSet;

public class LongestSubstring {
    public static void main(String[] args) {

        String s= "abcabcbb"; //wke -

        //sliding Window + HashMap

        HashMap<Character,Integer>map=new HashMap<>();

        int left=0;
        int max=0;

        for(int right=0;right<s.length();right++){
            char ch=s.charAt(right);
            if(map.containsKey(ch) && map.get(ch)>=left){
                left=map.get(ch)+1;
            }
            map.put(ch,right);

            max=Math.max(max,right-left+1);
        }
        System.out.println(max);

    }
}
