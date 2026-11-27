package DataStructurePractise.java.Strings.Medium;
import java.util.*;

//Input: s = "babad"
//Output: "bab"

public class longestpallindrome {
        public static void main(String[] args) {
            String s = "babad";
            String result = longestPalindrome(s);
            System.out.println("Longest Palindrome = " + result);
        }

        public static boolean isPalindrome(String s, int i, int j){
            while(i < j){
                if(s.charAt(i) != s.charAt(j)){
                    return false;
                }
                i++;
                j--;
            }

            return true;
        }
    public static String longestPalindrome(String s) {
        String ans = "";
        for(int i = 0; i < s.length(); i++){
            for(int j = i; j < s.length(); j++){
                if(isPalindrome(s, i, j)){
                    if(j - i + 1 > ans.length()){
                        ans = s.substring(i, j + 1);
                    }
                }
            }
        }
        return ans;
    }
    }


