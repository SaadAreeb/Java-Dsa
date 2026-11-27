package DataStructurePractise.java.Strings;
import java.util.*;
//Input: s = "race a car"
//Output: false
//Explanation: "raceacar" is not a palindrome.

public class validPallindrome {
    public static void main(String[] args) {
        String st="race a car";
        boolean isPallindrome=true;
        st = st.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        for(int i=0;i<st.length()/2;i++){
            int j=st.length()-1-i;
            if(st.charAt(i)!=st.charAt(j)) {
             isPallindrome=false;
             break;
            }
        }
        if(isPallindrome){
            System.out.println("its pallindrome");
        }
        else{
            System.out.println("its not");
        }
    }
}

