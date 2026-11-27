package delloite.programming;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RearrangebySign {
    public static void main(String[] args) {
        int[]num={3,1,-5,-2,2,-4};
        int[]arr=new int[num.length];

       int pos=0;
       int neg=1;

       for(int i=0;i<num.length;i++){
           if(num[i]>0){
               arr[pos]=num[i];
               pos+=2;
           }
           if(num[i]<0){
               arr[neg]=num[i];
               neg+=2;
           }
       }
        System.out.println(Arrays.toString(arr));
    }
}
