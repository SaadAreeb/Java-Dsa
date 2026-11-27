package DataStructurePractise.java.Bitwise;

public class powerof2 {
    public static void main(String[] args) {
        int n = 12;
        //2 ki power waley num me ek(1) set bit hoti hai to wo check krna hai
        //agr ek se zyada ayi to power of 2 nahi hoga

        int count = 0;
        while (n != 0) {
            if ((n & 1) != 0) {
                count++;
            }
            n = n >> 1;
        }
        System.out.println("Set bit count = " + count);
        if (count == 1) {
            System.out.println("Its power of 2");
        } else {
            System.out.println("Its not power of 2");
        }
    }
}

