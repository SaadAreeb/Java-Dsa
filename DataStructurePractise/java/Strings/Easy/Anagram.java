package DataStructurePractise.java.Strings.Easy;
import java.util.*;

// s = "anagram"
// t = "nagaram"

public class Anagram {
    public static void main(String[] args) {
     String s="anagram";
     String t="nagaram";
     boolean result=false;
     if(s.length()!=t.length()){
         result=false;
     }
         char[]chs=s.toCharArray();
     char[]cht=t.toCharArray();
        Arrays.sort(chs);
        Arrays.sort(cht);
        if(Arrays.equals(chs,cht)){
            result=true;
        }
        System.out.println(result);
    }

}














