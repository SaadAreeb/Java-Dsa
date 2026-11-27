package DataStructurePractise.java.StackandQueue;

import java.util.Stack;

public class outermost {
    public static void main(String[] args) {
        String s="(()())(())";
        Stack<Character> stack=new Stack<>();
        char[] ch=s.toCharArray();
        StringBuilder ans=new StringBuilder();

        for(int i=0;i<ch.length;i++){
            if(ch[i]=='('){
                if(!stack.isEmpty()){
                    ans.append(ch[i]);
                }
                stack.push(ch[i]);
            }
            else{
                stack.pop();
                if(!stack.isEmpty()){
                    ans.append(ch[i]);
                }
            }
        }
        System.out.println(ans.toString());
    }
}
