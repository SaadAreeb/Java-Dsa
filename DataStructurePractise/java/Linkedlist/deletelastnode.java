package DataStructurePractise.java.Linkedlist;

public class deletelastnode {
    static class node{
        int val;
        node next;

        node(int val){
            this.val=val;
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

        node four = new node(40);
                three.next=four;

        //delete last
        node temp = head;

        if(temp.next.next.next!=null){
            temp=temp.next.next;
        }
        temp.next=null;

        //print

        temp=head;
        while(temp!=null){
            System.out.println(temp.val+" ");
            temp=temp.next;
        }

    }
}
