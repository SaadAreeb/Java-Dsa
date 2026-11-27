package DataStructurePractise.java.Linkedlist;

public class size {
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
         int count=0;
        node temp = head;
        while(temp!=null){
            count++;
            temp=temp.next;
        }
        System.out.println(count);
    }
}
