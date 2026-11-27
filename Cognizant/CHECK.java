package Cognizant;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CHECK {
    public static void main(String[] args) {
        int n=11
                ;
            String s=Integer.toString(n);
            char[]ch=s.toCharArray();
            int max=ch[0]-'0';

            for(int i=0;i<ch.length;i++){
                if(max<ch[i]-'0'){
                    max=ch[i]-'0';
                }
            }
            System.out.println(max);;
        }
}
