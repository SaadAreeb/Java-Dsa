package DataStructurePractise.java.Recursion.Subsequence;

import java.util.ArrayList;

public class subsequenceofSum {
    public static void main(String[] args) {
        int[]nums={4, 9, 2, 5, 1};
        int n=nums.length;
        int k=10;
        int i=0;
        int s=0;
        ArrayList<Integer>list=new ArrayList<>();
        sum(nums,n,k,i,list,s);

    }
    static void sum(int[]nums,int n,int k,int i,ArrayList<Integer>list,int s){

        if(i==n){
           if(s==k){
               System.out.println(list);
           }
            return;
        }


        list.add(nums[i]);
        s+=nums[i];
        sum(nums,n,k,i+1,list,s);


        list.remove(list.size()-1);
        s-=nums[i];
        sum(nums,n,k,i+1,list,s);
    }
}
