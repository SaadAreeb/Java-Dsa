package DataStructurePractise.java.Recursion.leetcode;

public class PowByrec {
    public static void main(String[] args) {
        double num=2;
        int power=5;
        double ans=pow(num,power);
        System.out.println(ans);
    }
    static double pow(double num,int power){
     long p=power;
     if(p<0){
         p=-p;
     }
double store=helper(num,p,1.0);
     if(power<0){
         return 1.0/store;
     }
     return store;
    }

   static double helper(double num,long p,double store){
        if(p==0){
            return store;
        }
        if(p>0){
            if(p%2==1){
                store = num*store;
            }
            num=num*num;
            p=p/2;
        }
        return helper(num,p,store);
   }
}
