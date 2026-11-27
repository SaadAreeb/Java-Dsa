package DataStructurePractise.java.Linkedlist;

public class insertatEnd {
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

        node one=new node(10);
        head=one;

        node two=new node(20);
        one.next=two;

        node three= new node(30);
        two.next=three;

        //insert at start

        node top=new node(5);
        top.next=head;
        head=top;

        //INSERT AT END

        node temp = head;
        node end=new node(40);
        while(temp.next!=null){
            temp=temp.next;
        }
            temp.next=end;

        //print
        temp=head;
        while(temp!=null){

            System.out.println(temp.val+" ");
            temp=temp.next;
        }
    }
}
