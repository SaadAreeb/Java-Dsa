package DataStructurePractise.java.windowAndPointer;

import java.util.Arrays;
import java.util.HashSet;

public class minSumBeauti {
    public static void main(String[] args) {
        int n=16;
        int target=6;
        int sum=0;
        int num=1;

        HashSet<Integer>set=new HashSet<>();

        while(set.size()<n){

            boolean valid=true;

            for(int i:set) {
                if (i + num == target) {
                    valid = false;
                    break;
                }
            }
                if(valid){
                    set.add(num);
                    sum+=num;
                }
            num++;
        }

        System.out.println("Min Sum = "+sum);
    }
}
