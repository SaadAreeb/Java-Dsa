package DataStructurePractise.java.Recursion;

public class StringPallindrome {
    public static void main(String[] args) {
        String s="sabs";
        System.out.println(istrue(s,0,s.length()-1));
    }
    static boolean istrue(String s,int start,int end){
        char[]ch=s.toCharArray();

        if (start >= end) {
            return true;
        }
        // Characters don't match
        if (ch[start] != ch[end]) {
            return false;
        }

        return istrue(s,start+1,end-1);
    }
}
