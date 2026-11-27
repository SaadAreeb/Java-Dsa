package DataStructurePractise.java.Linkedlist;

public class traversal {
    static class node {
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

        //insert at top
        node top=new node(0);
        top.next=head;
        head=top;

        //insert at end
        node temp=head;
        node end= new node(40);

        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=end;

        //insert at position
        temp=head;
        node insert=new node(15);
        int position=2; //[0 , 10 , 20 , 30 , 40]
                        //[0 , 1  , 2  , 3  , 4 ]
        for(int i=0;i<position-1;i++){
            temp=temp.next;
        }
        insert.next=temp.next;
        temp.next=insert;

        //print
        temp = head;
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.next;
        }
    }
}
