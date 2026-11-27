package DataStructurePractise.java.windowAndPointer.slidingg;

import java.util.HashSet;

public class LongestSubstring {
    public static void main(String[] args) {
        String s="abcabcabc";
        HashSet<Character>set=new HashSet<>();
        char[] ch=s.toCharArray();
        int count=0;
        for(char c:ch){
            set.add(c);

        }

        System.out.println(set);
        System.out.println(set.size());
    }
}
