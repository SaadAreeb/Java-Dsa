package DataStructurePractise.java.windowAndPointer;

//      58           here 9 is bigger than 8 so 8 will borrow from 5
//     -19           borrow=1
//     ====
//      09

public class SubstractBorrow {
    public static void main(String[] args) {
        int num=1258;
        int num2=1569;
        int count=0;

        String s=Integer.toString(num);
        char[]ch=s.toCharArray();

        String s1=Integer.toString(num2);
        char[]ch2=s1.toCharArray();

        int lasts=ch.length-1;
        int lasts1=ch2.length-1;

        while(lasts>-1 && lasts1>-1){
            if(ch[lasts]<ch2[lasts1]){
                count++;

                lasts--;
                lasts1--;
            }
        }
        System.out.println(count);
    }
}
