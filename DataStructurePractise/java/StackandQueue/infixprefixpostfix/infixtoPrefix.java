package DataStructurePractise.java.StackandQueue.infixprefixpostfix;

import java.util.*;

public class infixtoPrefix {
    public static void main(String[] args) {
        String infix="A*(B+C-D)";
        char[]ch=infix.toCharArray();

        Stack<Character>stack=new Stack<>();
        StringBuilder output=new StringBuilder();

        rev(ch);

        for(int i=0;i<ch.length;i++){
            if(ch[i]==')'){
                ch[i]='(';
            }
           else if(ch[i]=='('){
                ch[i]=')';
            }
        }

        for(int i=0;i<ch.length;i++){
            if(Character.isLetterOrDigit(ch[i])){
                output.append(ch[i]);
            }
            else if(ch[i]==')'){
                stack.push(ch[i]);
            }
            else if(ch[i]=='('){
                while(!stack.isEmpty() && stack.peek()!=')'){
                    output.append(stack.pop());
                }
                //remove )
                if(!stack.isEmpty()){
                    stack.pop();
                }
            }
            else {
                while (!stack.isEmpty() &&
                        stack.peek() != ')' &&
                        precedence(stack.peek()) >= precedence(ch[i])) {
                    output.append(stack.pop());
                }
                stack.push(ch[i]);
            }

        }
        while (!stack.isEmpty()){
            output.append(stack.pop());
        }
        System.out.println(output.reverse());
    }
    static int precedence(char ch){
        if(ch=='+' || ch=='-') return 1;
        if(ch=='/' || ch=='*') return 2;
        if(ch=='^') return 3;

        return -1;
    }
    static char[] rev(char[]ch){
        int start=0;
        int end=ch.length-1;

            while(start<end){
                char temp=ch[start];
                ch[start]=ch[end];
                ch[end]=temp;

            start++;
            end--;
        }
        return ch;
    }
}
