package DataStructurePractise.java.Tree;

public class PreInPost {
    public static class node{
        int val;
        node left;
        node right;
        node(int val){
            this.val=val;
        }
    }
    public static void Preorder(node root){
        //preorder is root left right
        if(root==null) return;
        System.out.println(root.val);//root
        Preorder(root.left);//left
        Preorder(root.right);//right
    }

    public static void Inorder(node root){
        //Inorder is  left root right
        if(root==null) return;

        Inorder(root.left);//left
        System.out.println(root.val);//root
        Inorder(root.right);//right
    }

    public static void Postorder(node root){
        // left right root
        if(root==null) return;
        Postorder(root.left);
        Postorder(root.right);
        System.out.println(root.val);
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

        System.out.println("Preorder");
                Preorder(root);

        System.out.println();
        System.out.println("Inorder");
                Inorder(root);

        System.out.println();
        System.out.println("Postorder");
        Postorder(root);
    }
}
