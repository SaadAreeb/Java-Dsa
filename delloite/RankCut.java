package delloite;

import java.util.Arrays;
import java.util.Scanner;

//https://prepinsta.com/deloitte/coding-questions-and-answers/

//After JEE Mains, some students got admission into an engineering college.
// Now there is a class consisting of such n students, and the HOD came to
// it is time to select the class monitor. But He never gets all of them at
// one time. So he brought a register, every time he gets someone with less
// rank than the previous time he cut the name and wrote the name of the
// student and the rank.
//For a given number of ranks he gets each time, you have to predict how many
// names are cut in the list.

public class RankCut {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[]arr=new int[n];//	5, 3, 4, 2, 1, 6  - output - 3

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println(Arrays.toString(arr));

        int count=0;
        int min=arr[0];

        for(int i=0;i<arr.length;i++){
            if(arr[i]<min){
                min=arr[i];
                count++;
            }
        }
        System.out.println(count);
    }
}
