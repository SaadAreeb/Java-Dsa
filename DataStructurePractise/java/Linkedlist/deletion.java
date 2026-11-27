package DataStructurePractise.java.Linkedlist;

public class deletion {
    static class node{
        int val;
        node next;

        node(int val){
            this.val=val;
            this.next=next;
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


        if(head!=null) {
            head=head.next;
        }

        node temp = head;
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.next;
        }

    }
}
