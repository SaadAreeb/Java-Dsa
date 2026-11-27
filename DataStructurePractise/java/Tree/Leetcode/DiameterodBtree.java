package DataStructurePractise.java.Tree.Leetcode;

public class DiameterodBtree {
   public static class node{
        int val;
        node left;
        node right;

        node(int val){
            this.val=val;
        }

    }
    public static int height(node root){
        if((root==null) || (root.left==null && root.right==null) )return 0;


        return 1+Math.max(height(root.left),height(root.right));
    }
    public static int diameter(node root){
        if((root==null) || (root.left==null && root.right==null) )return 0;


        int leftMax=diameter(root.left);
        int rigthMax=diameter(root.right);

        int mid=height(root.left)+height(root.right);

        if(root.left!=null) mid++;
        if (root.right!=null) mid++;

        int max=Math.max(leftMax,Math.max(rigthMax,mid));

        return max;
    }
    public static void main(String[] args) {
        node root=new node(1);
        node a=new node(2);
        node b=new node(3);
        root.left=a;
        root.right=b;
        node c=new node(4);
        node d=new node(5);
        a.left=c;
        a.right=d;

        System.out.println(diameter(root));

    }
}
