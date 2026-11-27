package DataStructurePractise.java.StackandQueue;

class isStack{
    int top=-1;
    int[]st=new int[5];

    void push(int val){
        if(top==st.length-1){
            System.out.println("Full");
        }
        top++;
        st[top]=val;
    }

    int pop(int val){
        if(top==-1){
            System.out.println("Empty");
            return -1;
        }
        val=st[top];
        top--;
        return val;
    }

    int peek(int val){
        if(top==-1){
            System.out.println("Empty");
            return -1;
        }
        return st[top];
    }

}
public class stack{
    public static void main(String[] args) {

        isStack s =new isStack();
        s.push(1);
        s.push(2);
        s.push(3);

    }
}
