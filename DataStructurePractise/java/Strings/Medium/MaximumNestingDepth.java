package DataStructurePractise.java.Strings.Medium;
import java.util.*;

//Input: s = "(1+(2*3)+((8)/4))+1"
//Output: 3

public class MaximumNestingDepth {
    public static void main(String[] args) {
     String s="(1+(2*3)+((8)/4))+1";
     char[]ch=s.toCharArray();
        int depth=0;
        int maxdepth=0;
        for(int i=0;i<ch.length;i++){
            if (ch[i] == '(') {
                 depth++;
            }
            if(ch[i]==')'){
                depth--;
            }
            if(depth>maxdepth){
                maxdepth=depth;
            }
        }
        System.out.println(maxdepth);
    }
}
