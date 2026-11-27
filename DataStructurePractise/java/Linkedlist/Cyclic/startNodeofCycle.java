package DataStructurePractise.java.Linkedlist.Cyclic;

public class startNodeofCycle {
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

        node temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=head.next;
        node ans=startNode(head);
        //System.out.println(ans);
        if (ans != null) {
            System.out.println(ans.val);
        } else {
            System.out.println("No Cycle");
        }

    }
    static node startNode(node head){
        node slow=head;
        node fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if(slow==fast){
                slow=head;
                while(slow!=fast){
                    slow=slow.next;
                    fast=fast.next;
                }
                return slow;
            }
        }
        return null;
    }
}
