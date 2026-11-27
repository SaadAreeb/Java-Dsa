package DataStructurePractise.java.Strings.Easy;
import java.util.*;
//Input: s = "the sky is blue"
//Output: "blue is sky the"

public class Reversewords {
    public static void main(String[] args) {
        String s = "the sky is blue";

        StringBuilder Reversed=new StringBuilder();

        String [] words=s.split(" ");



        for(int i=words.length-1;i>=0;i--){
            Reversed.append(words[i]).append(" ");
            System.out.println(Reversed);

        }
        System.out.println();
        System.out.println("final result = "+Reversed.toString().trim());
    }
}
