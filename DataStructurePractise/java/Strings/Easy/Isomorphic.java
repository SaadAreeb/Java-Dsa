package DataStructurePractise.java.Strings.Easy;
import java.util.*;
//isomorphic matlab character with same

//Input: s = "egg", t = "add"
//Output: true

public class Isomorphic {
    public static void main(String[] args) {
        String s1="egg";
        String s2="add";
        boolean Noname=false;
        for(int i=0;i<s1.length();i++){
           for (int j=i+1;j<s1.length();j++){
                char a1=s1.charAt(i);
                char a2=s1.charAt(j);

                char b1=s2.charAt(i);
                char b2=s2.charAt(j);
                if(a1==a2 && b1==b2){
                    Noname=true;
                }
                if(a1!=a2 && b1!=b2){
                    Noname=false;
                }
            }
        }
        System.out.println(Noname);
    }
}
