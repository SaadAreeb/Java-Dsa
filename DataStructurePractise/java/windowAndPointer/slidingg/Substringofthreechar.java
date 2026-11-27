package DataStructurePractise.java.windowAndPointer.slidingg;

import java.util.HashMap;

public class Substringofthreechar {
    public static void main(String[] args) {
        String s= "aaacb";

        char[]ch=s.toCharArray();
        int[]lastseen={-1,-1,-1};
        int count=0;

        for(int i=0;i<ch.length;i++){

            lastseen[ch[i]-'a']=i; //uses ascii values to assign index


            if(lastseen[0]!=-1
                && lastseen[1]!=-1
                && lastseen[2]!=-1){

                int minIndex = Math.min(lastseen[0], Math.min(lastseen[1], lastseen[2]));
                count += minIndex + 1;
            }

        }
        System.out.println(count);
    }
}
