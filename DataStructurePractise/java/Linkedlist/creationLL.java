package DataStructurePractise.java.Linkedlist;

public class creationLL {
    static class Node{
        int val;
        Node next;

        Node(int val){
            this.val=val;
            this.next=null;
        }
    }
    public static void main(String[] args) {

        Node head=null;
        Node first=new Node(10);
        head=first;

        Node second=new Node(20);
        first.next=second;

        Node third=new Node(30);
        second.next=third;

        //printing the LL
        Node temp=head;

        while(temp!=null){
            System.out.print(temp.val+"  ");
            temp=temp.next;
        }
    }
}

