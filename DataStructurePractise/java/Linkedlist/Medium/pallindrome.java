package DataStructurePractise.java.Linkedlist.Medium;

public class pallindrome {
    static class node{
        int val;
        node next;
        node(int  val){
            this.val=val;
            this.next=null;
        }
    }
    public static void main(String[] args) {
        node head=null;

        node first = new node(1);
        head=first;
        node second = new node(2);
        first.next=second;
        node third = new node(3);
        second.next=third;
        node forth = new node(2);
        third.next=forth;
        node fifth = new node(1);
        forth.next=fifth;

        boolean ans=ispallindrome(head);
        System.out.println(ans);

    }
    static boolean ispallindrome(node head){
        if(head==null || head.next==null){
            return true;
        }

        //iski help se mid milgaya
        node slow=head;
        node fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        //comparing
        node firsthalf=head;
        node secondhalf=reversed(slow.next);

        while(secondhalf!=null) {
            if (firsthalf.val != secondhalf.val) {
                return false;
            }
            firsthalf=firsthalf.next;
            secondhalf=secondhalf.next;
        }
        return true;
    }
    static node reversed(node head){
        node current=head;
        node next=null;
        node prev=null;

        while(current!=null){
            next=current.next;
            current.next=prev;
            prev=current;
            current=next;
        }
        return prev;
    }
}
