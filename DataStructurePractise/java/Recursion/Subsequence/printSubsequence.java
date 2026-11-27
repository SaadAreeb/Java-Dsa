package DataStructurePractise.java.Recursion.Subsequence;

import java.util.ArrayList;
import java.util.Scanner;

public class printSubsequence {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int[] nums = new int[a];
        for(int j=0;j<a;j++){
            nums[j] =sc.nextInt();
        }

        int n=nums.length;
        int i=0;
        ArrayList<Integer>list=new ArrayList<>();
        sub(nums,n,i,list);
    }
    static void sub(int[]nums,int n,int i,ArrayList<Integer>list){


        if(i>=n){
            System.out.println(list);
            return;
        }
        list.add(nums[i]);
        sub(nums,n,i+1,list);//adding all the element

        list.remove(list.size()-1);//remove element one by one

        sub(nums,n,i+1,list);//skip and backtrack
    }
}
