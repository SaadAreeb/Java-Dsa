package DataStructurePractise.java.Bitwise;

public class Evenodd {
    public static void main(String[] args) {
        int n=15;
        if((n&1)==1){
            //used and operator the last bit of odd num are 1 and even are 2
            //acc to & operator 1&1==1 while 1&0==0
            System.out.println("Odd");
        }
        else {
            System.out.println("Even");
        }
    }
}
