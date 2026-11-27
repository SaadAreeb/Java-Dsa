package DataStructurePractise.java.StackandQueue;

import java.util.Stack;

public class Maxdepth {
    public static void main(String[] args) {
        String s="(1+(2*3)+((8)/4))+1";
        Stack<Character> stack=new Stack<>();
        char[]ch=s.toCharArray();
        int depth=0;

        for(int i=0;i<ch.length;i++){
            if(ch[i]=='('){
                stack.push(ch[i]);
                if(stack.size()>depth){
                    depth=stack.size();
                }
            }
            else if(ch[i]==')'){
                stack.pop();
            }
        }
        System.out.println(depth);
    }
}
