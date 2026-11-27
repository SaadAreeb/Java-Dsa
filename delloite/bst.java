package delloite;

//You are given an array nums of integers of length n that represents the
// traversal of a balanced binary search tree (BST). Your task is to construct
// this BST from the given array and return its level order serialization.
//
//A balanced BST is a tree in which the depth difference between the two subtrees
// of any node is not more than 1. If there are multiple possible balanced BSTs
// based on the given array, you should construct the tree that has more nodes as
// a left child than as a right child.
//
//Note: nums is sorted in a strictly increasing order and 'null' values of level
// order serialization are not included in the final output.

import java.util.LinkedList;
import java.util.Queue;
//https://unstop.com/blog/deloitte-coding-questions-answers
public class bst {
    public static class node{
        node left=null;
        node right=null;
        int  val;

        node(int val){
            this.val=val;
        }
    }

    public static void LevelOrder(node root){
        if(root==null){return;}

        Queue<node>q=new LinkedList<>();
        q.add(root);

        while(!q.isEmpty()){
            node curr=q.poll();

            System.out.println(curr.val+" ");

            if(curr.left!=null){
                q.add(curr.left);
            }
            if(curr.right!=null){
                q.add(curr.right);
            }
        }
    }

    public static node BuildTree(int[]nums,int start,int end){
        if(start>end){
            return null;
        }
        int mid=(start+end)/2;
        node root = new node(nums[mid]);

        root.left=BuildTree(nums,start,mid-1);
        root.right=BuildTree(nums,mid+1,end);

        return root;
    }

    public static void main(String[] args) {
     int [] nums=
             {-10 ,-9 ,-8 ,-7, -6,-5, -4,-3 ,-2, -1,
                     0, 1, 2 ,3 ,4, 5 ,6 ,7 ,8, 9};
     node root=BuildTree(nums,0, nums.length-1);
        LevelOrder(root);
    }

}
