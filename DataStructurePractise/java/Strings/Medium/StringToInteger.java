package DataStructurePractise.java.Strings.Medium;
import java.util.*;

//Input: s = "1337c0d3"    -    Output: 1337
//Input: s = "words and 987"   -   Output: 0
//Input: s = "42"   -     Output: 42

public class StringToInteger {
    public static void main(String[] args) {
        String s="-042";
        char[]ch=s.toCharArray();
        int i=0;
        while(i < ch.length && ch[i] == ' ') {
            i++;
        }
        int sign = 1;
        if(i < ch.length && ch[i] == '+' || ch[i] == '-'){
            if(ch[i] == '-'){
                sign = -1;
            }
            i++;
        }
        int num=0;
        for(;i<ch.length;i++){
            if(!Character.isDigit(ch[i])){
                break;
            }
            int digit = ch[i] - '0';
            num = num * 10 + digit;
            if(sign == 1 && num > Integer.MAX_VALUE){
                System.out.println(Integer.MAX_VALUE);
            }

            if(sign == -1 && -num < Integer.MIN_VALUE){
                System.out.println(Integer.MIN_VALUE);
            }
        }
        System.out.println(num);
    }
}
