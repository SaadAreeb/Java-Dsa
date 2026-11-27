package delloite;


import java.util.*;


public class cube {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        int a1 = sc.nextInt();
        int a2 = sc.nextInt();
        long sum=0;

        for(int i=a1;i<=a2;i++){
            sum+=(long)i*i*i;
        }
        System.out.println(sum);


    }
}
