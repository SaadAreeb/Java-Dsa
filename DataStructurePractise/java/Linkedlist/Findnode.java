package DataStructurePractise.java.Linkedlist;

public class Findnode {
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

        findNode(head);


    }
    static void findNode(node head){
        node slow=head;
        node fast=head;
        int n=2;

        for(int i=0;i<n;i++) {
            fast = fast.next;
        }
            while(fast!=null){
                slow=slow.next;
                fast=fast.next;
            }
        System.out.println(slow.val);

    }
}
