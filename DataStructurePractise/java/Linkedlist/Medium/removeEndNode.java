package DataStructurePractise.java.Linkedlist.Medium;

public class removeEndNode {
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
        int n =3;

        node first = new node(10);
        head=first;
        node second = new node(20);
        first.next=second;
        node third = new node(30);
        second.next=third;
        node forth = new node(40);
        third.next=forth;
        node fifth = new node(50);
        forth.next=fifth;

        node ans=remove(head,n);
        node temp=ans;
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.next;
        }
    }

    static node remove(node head,int n){
        node dummy=new node(0);
        dummy.next=head;
        node slow=dummy;
        node fast =dummy;
        for(int i=0;i<n;i++) {
            fast = fast.next;
        }
            while(fast!=null){
                slow=slow.next;
                fast=fast.next;
        }
            slow.next=slow.next.next;
        return dummy.next;
    }
}
