package DataStructurePractise.java.Linkedlist;

public class deleteatindex {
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

        node four = new node(40);
        three.next=four;

        node temp =head;
        int position = 1;
        for(int i=0;i<position-1;i++){
            temp=temp.next;
        }
        temp.next=temp.next.next;

        temp=head;
        while(temp!=null){
            System.out.println(temp.val+" ");
            temp = temp.next;
        }
    }
}
