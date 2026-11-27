package DataStructurePractise.java;

import java.util.Arrays;
import java.util.HashMap;

public class max {
    public static void main(String[] args) {
       String s="bbadbbababb";
       char []ch=s.toCharArray();

       HashMap<Character,Integer>map=new HashMap<>();

       for(int i=0;i<ch.length;i++){
           map.put(ch[i],map.getOrDefault(ch[i],0)+1);
       }

       char letter=0;
       int max=0;

       for(char c:map.keySet() ){
           if(map.get(c)>max || (map.get(c) == max && c < letter)){

               max=map.get(c);
               System.out.println("nun = "+max);
               letter=c;
               System.out.println("letter = "+letter);
           }
       }
        System.out.println(letter);
        System.out.println(max);

        for(int i=0;i<ch.length;i++){
            if(ch[i]==letter){
                ch[i]='x';
            }
        }
        String ans=new String(ch);
        System.out.println(ans);

        }
    }
