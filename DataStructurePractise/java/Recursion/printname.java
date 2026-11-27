package DataStructurePractise.java.Recursion;

public class printname {
    public static void main(String[] args) {
        //String name = "Saad";
        int n=10;
        printname(n);
    }
    static void printname(int n){
        //base condition
        if(n==0){
            return;
        }
        //recursive call
        System.out.println("Saad");
        printname(n-1);
    }
}
