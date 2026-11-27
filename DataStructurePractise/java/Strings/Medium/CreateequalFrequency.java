package DataStructurePractise.java.Strings.Medium;
//2423
//Input: word = "abcc"
//Output: true
//Explanation: Select index 3 and delete it: word becomes "abc" and
// each character has a frequency of 1.

import java.util.HashMap;
import java.util.HashSet;

public class CreateequalFrequency {
    public static void main(String[] args) {
      String s="abcc";
      boolean check=true;
      char[]ch=s.toCharArray();
        HashMap<Character,Integer>map=new HashMap<>();
        for(char c:ch){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        for(char c1=0;c1< ch.length;c1++) {
            for (char c2 = c1; c2 < ch.length; c2++) {
                if (ch[c1] == ch[c2]) {

                }
            }

        }
    }
}

