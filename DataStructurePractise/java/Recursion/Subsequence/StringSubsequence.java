package DataStructurePractise.java.Recursion.Subsequence;

import java.util.ArrayList;

public class StringSubsequence {
    public static void main(String[] args) {
        String st="abc";
        int n=st.length();
        int i=0;

        ArrayList<Character>list=new ArrayList<>();
        sub(st,n,i,list);

    }
    static void sub(String st,int n,int i ,ArrayList<Character>list){
if(i==n){
    System.out.println(list);
    return;
}
list.add(st.charAt(i));
sub(st,n,i+1,list);

list.remove(list.size()-1);
    sub(st,n,i+1,list);

    }
}
