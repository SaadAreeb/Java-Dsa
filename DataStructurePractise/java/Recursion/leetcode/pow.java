package DataStructurePractise.java.Recursion.leetcode;


public class pow{
    static double re(double num, int power){
        long p=power;
        System.out.println("p is = "+ p);
        double store=1.0;

        if(p<0){
            p=-p;
            System.out.println("p is negative = "+p);
        }
        while(p>0){
            if(p%2==1) {
                store = num * store;
                System.out.println("store"+"("+store+") = "+"num"+"("+num+")"+"*"+"store"+"("+store+")");
            }
            num = num * num;
            System.out.println("num"+"("+num+") = "+"num"+"("+num+")"+"*"+"num"+"("+num+")");
            p = p / 2;
            System.out.println("p = "+p);

        }
        if(power<0){
            System.out.println("storing i process = "+1.0+"/"+store);
            return 1.0 / store;


        }
        return store;
    }

    public static void main(String[] args) {
        double num=2;
        int power=24;

       double ans= re(num,power);
        System.out.println(" ");
        System.out.println("final ans = "+ans);
    }
}