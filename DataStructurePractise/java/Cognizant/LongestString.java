package DataStructurePractise.java.Cognizant;

//Input: s = "abccccdd"
//Output: 7
//Explanation: One longest palindrome
// that can be built is "dccaccd", whose length is 7.

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

public class LongestString {
    public static void main(String[] args) {

        String s="abccccdd";
        int count=0;
        char[]ch=s.toCharArray();


        HashMap<Character,Integer>map=new HashMap<>();

        for(int i=0;i<ch.length;i++){
            map.put(ch[i],map.getOrDefault(ch[i],0)+1);
        }

        boolean valid=false;

        for(char i:map.keySet()){

            if(map.get(i)%2==0){
                count+= map.get(i);
            }

            else {
                count += map.get(i) - 1;
                valid = true;
            }
        }

        if(valid){
            count++;
        }
        System.out.println(count);
    }
}
