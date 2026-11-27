package delloite.programming;

public class pallindromenum {
    public static void main(String[] args) {
        int n=122;
        if(isPallindrome(n)==n){
            System.out.println(true);
        }
        else{
            System.out.println(false);
        }
        System.out.println(isPallindrome(n));
    }
    static int isPallindrome(int n){
        int rev=0;
        while(n!=0){
            int temp=n%10;
            rev=rev*10+temp;
            n=n/10;
        }
        return rev;
    }
}
