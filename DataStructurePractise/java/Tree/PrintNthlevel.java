package DataStructurePractise.java.Tree;

public class PrintNthlevel {
    public static class node{
            int val;
            node left;
            node right;

            node(int val){
                this.val=val;
            }
        }
        public static void nth(node root,int n){
        if(root==null) return;
        if(n==1)    System.out.println(root.val);
            nth(root.left,n-1);
            nth(root.right,n-1);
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
                        node e=new node(6);
                        node f=new node(7);
                        b.left=e;
                        b.right=f;
                        nth(root,3);
    }
}
