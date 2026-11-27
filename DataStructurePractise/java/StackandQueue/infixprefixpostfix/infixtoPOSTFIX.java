package DataStructurePractise.java.StackandQueue.infixprefixpostfix;

import com.sun.source.tree.BreakTree;

import java.util.Stack;

public class infixtoPOSTFIX {
    public static void main(String[] args) {

        String infix="A*(B+C-D)";
        char[]ch = infix.toCharArray();

        StringBuilder output=new StringBuilder();
        Stack<Character>stack=new Stack<>();

        for(int i=0;i< ch.length;i++){
            if((ch[i]>='A' && ch[i]<='Z')||(ch[i]>='a' && ch[i]<='z')){
                output.append(ch[i]);
            }
            else if(ch[i]=='('){
                stack.push(ch[i]);
            }
            else if(ch[i]==')'){
                while(!stack.isEmpty() && stack.peek()!='('){
                    output.append(stack.pop());
                }
                //remove (
                if(!stack.isEmpty()){
                    stack.pop();
                }
            }


            else{
                while(!stack.isEmpty() &&
                        stack.peek()!='(' &&
                        precedence(stack.peek()) >= precedence(ch[i]) ){
                    output.append(stack.pop());
                }
                stack.push(ch[i]);
            }
        }
        // Empty remaining operators
        while (!stack.isEmpty()) {
            output.append(stack.pop());
        }

        System.out.println(output);
    }
    static int precedence(char ch) {

            if(ch=='+' || ch=='-') return 1; //lowest precedence
            if(ch=='*' || ch=='/') return 2; //second lowest
            if(ch== '^') return 3; // second highest precedence

        return -1;
    }

}
