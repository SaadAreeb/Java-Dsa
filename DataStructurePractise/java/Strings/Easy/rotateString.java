package DataStructurePractise.java.Strings.Easy;
import java.util.*;

//Input: s = "abcde", goal = "cdeab"
//Output: true

public class rotateString {
    public static void main(String[] args) {
        String s = "abcde";
        String g = "cdeab";
        boolean result;
        if(s.length()!=g.length()){
            result=false;
        }
        if ((s + s).contains(g)) {
            result=true;
        }
        else {
            result=false;
        }
        System.out.println(result);
    }
}