package DataStructurePractise.java.Tree;

import java.util.LinkedList;
import java.util.Queue;

public class Bfs {
    public static class node{
        int val;
        node left;
        node right;

        node(int val){this.val=val;}
    }
     static void bfs(node root){
         Queue<node> q =new LinkedList<>();
         if(root!=null) q.add(root);

         while(!q.isEmpty()){
             node temp=q.peek();
             if(temp.left!=null) q.add(temp.left);
             if(temp.right!=null)q.add(temp.right);
             System.out.println(temp.val+" ");
             q.remove();
         }

     }
    public static void main(String[] args) {
        node root=new node(2);
                node a=new node(4);
                node b=new node(10);
                root.left=a;
                root.right=b;
                node c=new node(6);
                node d=new node(5);
                a.left=c;
                a.right=d;
                node e=new node(11);
                b.right=e;
                bfs(root);
    }
}
