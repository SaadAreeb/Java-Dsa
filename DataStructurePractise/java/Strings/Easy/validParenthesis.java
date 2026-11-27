package DataStructurePractise.java.Strings.Easy;

import java.util.*;

//Input: s = "((()))"
//Output: "(())"

public class validParenthesis {
    public static void main(String[] args) {

        String s = "((()))";
        String ans = "";
        int removeParen = 0;

        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);

            System.out.println("\ni = " + i + ", ch = " + ch);

            if(ch == '('){
                if(removeParen > 0){
                    System.out.println("Adding ( to ans");
                    ans = ans + ch;
                }
                removeParen++;
            }
            else {
                removeParen--;
                if(removeParen > 0){
                    System.out.println("Adding ) to ans");
                    ans = ans + ch;
                }
            }

            System.out.println("removeParen = " + removeParen);
            System.out.println("ans = " + ans);
        }

        System.out.println("\nFinal Answer = " + ans);
    }
}