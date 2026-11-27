package DataStructurePractise.java.Tree.Leetcode;

import java.util.*;

public class LevelOrderTraversall {
    public static class node {
        int val;
        node left = null;
        node right = null;

        node(int val) {
            this.val = val;
        }
    }

    public static void LevelOrder(node root) {
        if (root == null) {return;}
        Queue<node> q = new LinkedList<>();
        q.add(root);

        while(!q.isEmpty()){

            node curr=q.poll();
            System.out.print(curr.val + " ");

            if(curr.left!=null){
                q.add(curr.left);
            }
            if(curr.right!=null){
                q.add(curr.right);
            }
        }
}

    public static void main(String[] args) {

    }

}
