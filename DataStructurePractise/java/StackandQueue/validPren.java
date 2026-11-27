package DataStructurePractise.java.StackandQueue;

import java.util.ArrayDeque;
import java.util.Deque;

public class validPren {
    public static void main(String[] args) {
        String s="(){}}{";
        int i=0;
        System.out.println(isTrue(s,i));

    }
    static boolean isTrue(String s,int i){
        char []ch=s.toCharArray();
        Deque<Character> stack = new ArrayDeque<>();
        for(;i<ch.length;i++){
            if(ch[i]=='(' || ch[i]=='[' || ch[i]=='{'){
                stack.push(ch[i]);
            }
            if(ch[i]==')' || ch[i]==']' || ch[i]=='}'){
                if(stack.isEmpty()){
                    return false;
                }

                char top=stack.peek();
                if((top == '(' && ch[i] == ')') ||
                        (top == '[' && ch[i] == ']') ||
                        (top == '{' && ch[i] == '}')){
                    stack.pop();
                }
                 else{
                     return false;
                }
            }
        }
        return stack.isEmpty();
    }
}
