package DataStructurePractise.java.Strings.Easy;
import java.util.*;
//Input: strs = ["flower","flow","flight"]
//Output: "fl"
public class LongestCommonPrefix {
    public static String prefix(String[]s){
        String first=s[0];
        for(int i=0;i<first.length();i++){
            char ch=first.charAt(i);
            for(int j=1;j<s.length;j++){
                if(i>=s.length || s[j].charAt(i)!=ch){
                    return first.substring(0,i);
                }
            }

        }
        return first;
    }

    public static void main(String[] args) {
String [] s={"flower","flow","flight"};
        System.out.println(prefix(s));
    }
}
