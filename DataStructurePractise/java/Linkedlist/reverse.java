package DataStructurePractise.java.Linkedlist;

public class reverse {
    static class Node{
        int val;
        Node next;


        Node(int val){
            this.val=val;
            this.next=null;
        }
    }
    public static void main(String[] args) {

        //CREATION OF LL

        Node head=null;

        Node first=new Node(10);
        head=first;

        Node second=new Node(20);
        first.next=second;

        Node third=new Node(30);
        second.next=third;

        //reverse the LL


        Node current=head;
        Node next=null;
        Node prev = null;


        while(current!=null){
            // Step 1: Save the next node
            next = current.next;

            // Step 2: Reverse the link
            current.next = prev;

            // Step 3: Move prev forward
            prev = current;

            // Step 4: Move current forward
            current = next;

        }

    }
}
