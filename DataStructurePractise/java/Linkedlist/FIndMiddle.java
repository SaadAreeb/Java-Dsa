package DataStructurePractise.java.Linkedlist;

public class FIndMiddle {
    static class node{
        int val;
        node next;

        node(int val) {
            this.val = val;
            this.next = null;
        }
    }

    public static void main(String[] args) {
        node head=null;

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

        findmid(head);

    }
    static void findmid(node head){
        node fast=head;
        node slow=head;

        while (fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        System.out.println(slow.val);
    }
}
