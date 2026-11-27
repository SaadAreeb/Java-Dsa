package delloite;

import java.util.Arrays;

public class LazyString {
    public static void main(String[] args) {
        String a="ABCD";
        String b= "BACD"; // output=ACD

        int m=a.length();
        int n=b.length();

        int[][]dp=new int[m+1][n+1];

        for(int i=1;i<=m;i++){
            for(int j=1;j<=n;j++){

                if (a.charAt(i - 1) == b.charAt(j - 1)) {
                    dp[i][j]=1+dp[i-1][j-1];
                }
                else{
                    dp[i][j]=Math.max(dp[i-1][j],dp[i][j-1]);
                }
            }
        }
        String ans="";
        if(a.length()>b.length()){
            ans=a;
        }
        else if(a.length()<b.length()){
            ans=b;
        }
        System.out.println(dp[m][n]);
    }
}
