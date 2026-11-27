package DataStructurePractise.java.Recursion.leetcode;

public class atoiRec {
    public static void main(String[] args) {
        String s=" -0214";
        int ans=is(s);
        System.out.println(ans);
    }
    static int is(String s){
        char [] ch= s.toCharArray();
        int i=0;
        while(i< ch.length && ch[i]==' '){
            i++;
        }

        int sign=1;
        if(ch[i]=='+' || ch[i]=='-'){
            if (ch[i]=='-'){
                sign=-1;
            }
            i++;
        }

        return helper(ch,0,i,sign);

    }
    static int helper(char[]ch,int num,int i,int sign){
        if(i>=ch.length){
            return num*sign;
        }
        if(!Character.isDigit(ch[i])){
    return num*sign;
}
        int digit =ch[i]-'0';
        num=num*10+digit;

        if(sign == 1 && num > Integer.MAX_VALUE){
            return Integer.MAX_VALUE;
        }

        if(sign == -1 && -num < Integer.MIN_VALUE){
            return Integer.MIN_VALUE;
        }
        return helper(ch,num,i+1,sign);
    }
}
