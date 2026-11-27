package delloite;

//https://unstop.com/blog/deloitte-coding-questions-answers

import java.util.*;

public class WordBreak {
    public static void main(String[] args) {

        List<String> wordDict =
                Arrays.asList("apple", "pen");

        String s="applepenapple";
        boolean[]dp=new boolean[s.length()+1];

        dp[0]=true;

        for(int i=1;i<=s.length();i++){
            for(int j=0;j<1;j++){
                String word=s.substring(j,i);

                if(dp[j] && wordDict.contains(word)){
                    dp[i]=true;
                    break;
                }
            }
        }
        System.out.println(dp[s.length()]);
    }
}
