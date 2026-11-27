package DataStructurePractise.java;

public class divbiv {
    public static void main(String[] args) {
        int m=6;
        int n=30;

        int divsum=0;

        // div
            for (int i = 0; i < n; i++) {
                divsum += i * m;
            if(i*m>=n){
                break;
            }
        }

        //no div
        int nodiv=0;
        for(int i=1;i<n;i++){
            if(i%m!=0){
                nodiv+=i;
            }
        }
        int ans=nodiv-divsum;
        ans=Math.abs(ans);
        System.out.println(divsum);
        System.out.println(nodiv);
        System.out.println(ans);
    }
}
