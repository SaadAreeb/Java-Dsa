package DataStructurePractise.java.Strings.Easy;
import java.util.*;
//Input: num = "4206"
//Output: ""
//Explanation: There are no odd numbers in "4206".


public class LargestOddNum {
    public static void main(String[] args) {
String s="3206";
for(int i=s.length()-1;i>=0;i--){
    char ch=s.charAt(i);
int digit=ch-'0';
    if(digit%2!=0){
        System.out.println(s.substring(0,i+1));

    }
}
       // System.out.println(" ");
    }
}
