package practise;


//Input: n = 7
//Output: 6
//Explanation: Details of the tournament:
//- 1st Round: Teams = 7, Matches = 3, and 4 teams advance.
//- 2nd Round: Teams = 4, Matches = 2, and 2 teams advance.
//- 3rd Round: Teams = 2, Matches = 1, and 1 team is declared the winner.
//Total number of matches = 3 + 2 + 1 = 6.


public class RandomQues {
    public static void main(String[] args) {
        int n = 3;
        System.out.println(match(n));
    }
    static int match(int n){
        int matches = 0;
        int store = 0;
        if(n==1 || n==0){
            return 0;
        }
        if(n%2==0){
            matches=n/2;
            store+=matches;
            if(matches%2!=0){
              matches=(n-1)/2;
                store+=matches;
            }
        }
       else if(n%2!=0){
          matches=((n-1)/2)+1;
          store+=matches;
            if (matches % 2 == 0) {
                store += (matches / 2);
            }
            else {
                store += (matches / 2)-1;
            }
        }

        return store;
    }
}


//if (n % 2 != 0) {
//            int odd = n - 1;
//            if (odd % 2 == 0) {
//                matches = (odd / 2) + 1;
//                store = matches;
//            }
//            if (matches % 2 == 0) {
//                store += matches / 2;
//            }
//        } else {
//
//            if (n % 2 == 0) {
//                matches = (n / 2);
//                store = matches;
//            }
//            if (matches % 2 == 0) {
//                store += matches / 2;
//
//            }
//        }