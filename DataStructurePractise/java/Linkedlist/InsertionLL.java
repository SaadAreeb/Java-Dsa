package DataStructurePractise.java.Linkedlist;

public class InsertionLL {

    static class node{
        int val;
        node next;

        node(int val){
            this.val= val;
            this.next=null;
        }
    }

    public static void main(String[] args) {

        node head=null;
        node first=new node(10);
        head=first;

        node second=new node(20);
        first.next=second;

        node three = new node(30);
        second.next=three;

        //insertion at top
        node insert = new node(7);
        insert.next=head;
        head=insert;

        //prints
        node temp=head;
        while(temp!=null){
            System.out.println(temp.val+" ");
            temp=temp.next;
        }

    }
}
