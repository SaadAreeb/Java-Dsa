package delloite;
//Problem Statement 5: Leo is fascinated by the concepts of Greatest Common Divisor
// (GCD) and Least Common Multiple (LCM). Alice gives him an array and challenges
// him to find how many pairs (i, j) in the array satisfy a particular condition.
// defines GL(i, j) as the difference between LCM(A[i], A[j]) and GCD(A[i], A[j]),
// where i and j are indices of the array and 0<=i < j < N.
//
//Your task is to help Leo count how many pairs (i, j) in the array satisfy
// GL(i, j) = 0. Return the total number of such pairs
public class LcmHcf {
    public static void main(String[] args) {
        int[]nums ={4, 4, 7, 7};

        int count=0;
        for(int i=0;i< nums.length;i++){
            for (int j=i+1;j<nums.length;j++){
                if(gcd(nums[i],nums[j])-lcm(nums[i],nums[j])==0){
                    count++;
                }
            }
        }

        System.out.println(count);
    }
    static int lcm(int first,int last){
        return (first)/gcd(first,last)*last;
    }

    static int gcd(int first,int last){

        if(last==0)return first;

        while(last!=0){
            int temp=last;
            last=first%last;
            first=temp;
        }
        return first;
    }
}
