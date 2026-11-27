package DataStructurePractise.java.Recursion;

public class printnum {
    public static void main(String[] args) {
        int n=5;
        int count =1;
        countNum(n,count);
    }
    static void countNum(int n,int count){
        if(count>n){
            return;
        }
        countNum(n,count+1);
        System.out.println(count);
    }
}
