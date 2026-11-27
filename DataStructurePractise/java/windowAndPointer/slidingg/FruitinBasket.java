package DataStructurePractise.java.windowAndPointer.slidingg;

import java.util.HashMap;


public class FruitinBasket {
    public static void main(String[] args) {
        int[]nums={1,1,3,3,4};
        HashMap<Integer,Integer>map=new HashMap<>();
        int l =0;
        int r=0;
        int maxlen=0;

        while(r<nums.length){
            map.put(nums[r], map.getOrDefault(nums[r], 0) + 1);

            while(map.size()>2){
            map.put(nums[l],map.get(nums[l])-1);

            if(map.get(nums[l])==0){
                map.remove(nums[l]);                                                    
            }
            l++;
            }
             maxlen=Math.max(maxlen,r-l+1);
r++;
            }
        System.out.println(maxlen);
        }
}
