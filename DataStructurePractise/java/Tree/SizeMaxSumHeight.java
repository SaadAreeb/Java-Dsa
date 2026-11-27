package DataStructurePractise.java.Tree;

public class SizeMaxSumHeight {
    public static class node{
        int val;
        node left;
        node right;

        node(int val){
            this.val=val;
        }
    }
    public static int size(node root){
        if(root==null) return 0;
        return 1+size(root.left)+size(root.right);
    }
    public static int sum(node root){
        if(root==null) return 0;
        return root.val+sum(root.left)+sum(root.right);
    }
    public static int max(node root){
        if(root==null) return Integer.MIN_VALUE;
        int a=root.val;
        int left=max(root.left);
        int right=max(root.right);
        return Math.max(a,Math.max(left,right));
    }
public static int height(node root){
        if(root==null) return 0;
        if(root.left==null && root.right==null) return 0;
        return 1+Math.max(height(root.left),height(root.right));
}
    public static void main(String[] args) {
        node root=new node(2);
        node a=new node(3);
        node b=new node(4);
        root.left=a;
        root.right=b;
        node c=new node(5);
        node d=new node(6);
        a.left=c;
        a.right=d;
        node e=new node(7);
        b.right=e;
        System.out.println("Size = "+size(root));
        System.out.println("Sum = "+sum(root));
        System.out.println("Max = "+max(root));
        System.out.println("Height = "+height(root));


    }
}
