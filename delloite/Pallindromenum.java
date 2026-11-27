package delloite;

import java.util.HashMap;

public class Pallindromenum {
    public static void main(String[] args) {
        int n=121;
        if (n == rev(n)) {

        }
        System.out.println(rev(n));
    }

    static int rev(int n) {
        int rever = 0;
        while (n > 0) {
            int temp = n % 10;
            rever = rever * 10 + temp;
            n = n / 10;
        }
        return rever;
    }
}
