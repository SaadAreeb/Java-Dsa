package DataStructurePractise.java.array.medium;
import java.util.*;
//Input: nums = [100,4,200,1,3,2]
//Output: 4
//Explanation: The longest consecutive elements sequence is [1, 2, 3, 4].
// Therefore its length is 4.

public class LongestConsecutiveSubstring {
    public static void main(String[] args) {
        int[] arr = {100, 4, 200, 1, 3, 2};
        HashSet<Integer>set=new HashSet<>();
        for(int i:arr){
            set.add(i);
        }
        System.out.println(set);
        int Sequence=0;
        for(int i:set){
            if(!set.contains(i-1)){
                int current=i;
                int count=1;
                while(set.contains(current+1)){
                    current++;
                    count++;
                }
                Sequence=Math.max(count,Sequence);
            }

        }
        System.out.println(Sequence);
    }
}


