package DataStructurePractise.java.Linkedlist.Medium;

public class merge {
    static class node{
        int val;
        node next;
        node(int val){
            this.val=val;
            this.next=null;
        }
    }

    public static void main(String[] args) {
        node head1 = null;

        node first1 = new node(10);
        head1 = first1;

        node second1 = new node(30);
        first1.next = second1;

        node third1 = new node(50);
        second1.next = third1;

        node head2 = null;

        node first2 = new node(20);
        head2 = first2;

        node second2 = new node(40);
        first2.next = second2;

        node third2 = new node(60);
        second2.next = third2;

        node ans=merge(head1,head2);
        node temp=ans;
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.next;
        }
    }

    static node merge(node head1,node head2){
        node dummy = new node(-1);
        node tail=dummy;

        while(head1!=null && head2!=null) {
            if (head1.val <= head2.val) {
                tail.next = head1;
                head1 = head1.next;

            }
            else{
                tail.next=head2;
                head2=head2.next;
            }
            tail=tail.next;
        }
        if(head1!=null){
            tail.next=head1;
        }
        if(head2!=null){
            tail.next=head2;
        }
        return dummy.next;
    }
}
