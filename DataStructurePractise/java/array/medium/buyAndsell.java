package DataStructurePractise.java.array.medium;
import java.util.*;

//Input: arr = [10, 7, 5, 8, 11, 9]
//Output: 6
//Explanation: Buy on day 3 (price = 5) and sell on day 5 (price = 11),
// profit = 11 - 5 = 6.

public class buyAndsell {
    static int StockSale(int[]nums) {
        int buy=nums[0];
        int maxprofit = 0;
        for (int i = 0; i < nums.length; i++) {
           if(nums[i]<buy){
              buy=nums[i];
           }
           int profit=nums[i]-buy;
           if(profit>maxprofit){
               maxprofit=profit;
           }
            }
        return maxprofit;
    }
    public static void main(String[] args) {
        int[]nums={10, 7, 5, 8, 11, 9};
        System.out.println(StockSale(nums));
    }
}
