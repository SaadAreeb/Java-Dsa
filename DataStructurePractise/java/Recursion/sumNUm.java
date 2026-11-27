package DataStructurePractise.java.Recursion;

public class sumNUm {
    public static void main(String[] args) {
        int n=5;
        int i=1;
        int sum=1;
        System.out.println(sum(n,i,sum));
    }
    static int sum(int n,int i,int sum){
        if(i>n){
            return sum;
        }
        return sum(n,i+1,sum+i);
    }
}
