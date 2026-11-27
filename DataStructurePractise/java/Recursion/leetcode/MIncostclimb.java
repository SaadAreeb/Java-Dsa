package DataStructurePractise.java.Recursion.leetcode;

public class MIncostclimb {
    public static void main(String[] args) {
        int[]n={1,100,1,1,1,100,1,1,100,1};
        int len=n.length;
        System.out.println(min(n,len-1));
    }
    static int min(int[]n,int idx){
        if(idx==0 || idx==1){
            return n[idx];
        }
        return n[idx]+Math.min(min(n,idx-1),min(n,idx-2));
    }
}
// time complexity =  0(2n)
