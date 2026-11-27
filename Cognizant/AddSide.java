package Cognizant;
//Maria is a math's teacher. She has an array A containing N integers, starting from 1
//up till N. She gives her students a problem, wherein they are required to create an
//array B where each element is sum of adjacent elements of array A i.e., B[i] = A[i] +
//A[i+1]. The last element of B should be sum of last and the first element.
//She also gives an integer X; the students are required to return the sum of only
//those elements of array B which are completely divisible by X.

//Example 1:
// input1 : 10
// input2 : 2
//Output: 0
//The value N is 10, array A = {1,2,3,4,5,6,7,8,9,10} and X = 2. Array B will be
//{3,5,7,9,11,13,15,17,19,11}
//There are no elements of array B which are divisible by 2, hence 0 is returned as the
//output.
public class AddSide {
    public static void main(String[] args) {
        int a=6;
        int X=3;
        System.out.println(ans(a,X));
    }
    static int ans(int a,int X){
        int start=0;
        int next=1;
        int count=0;

        int[]arr=new int[a];

        for(int i=0;i<a;i++){
            arr[i]=1+i;
        }

        int[]sum=new int[arr.length];

        while(next<arr.length){

            sum[start]=arr[start]+arr[next];

            start++;
            next++;
        }
        sum[sum.length-1]=arr[0]+arr[arr.length-1];
        for(int i=0;i< sum.length;i++){
            if(sum[i]%X==0){
                count+=sum[i];
            }
        }
        return count;
    }
}
