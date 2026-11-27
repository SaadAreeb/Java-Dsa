package DataStructurePractise.java.Greedy;

public class ValidParenthesis {
    public static void main(String[] args) {
        String s="(*))";
        System.out.println(isParenthesis(s));
    }
    static boolean isParenthesis(String s){

        int count=0;


        char[] ch=s.toCharArray();
        for(int i=0;i<ch.length;i++){
            if(ch[i]=='('){
                count++;
            }
            else if(ch[i]==')'){
                count--;
            }
            if(ch[i]=='*' && count>0){
                ch[i]='(';
            }
            else if(ch[i]=='*' && count<0){
                ch[i]=')';
            }
        }
        if(count==0){
            return true;
        }
        return false;
    }

}
