package DataStructurePractise.java.Recursion.includeexclude;

public class coinchange2 {
    public static void main(String[] args) {
        int []coin={1,2,5};
        int amount=5;
        int count =0;
        int sum=0;
        int n=coin.length;

        for(int i=0;i<n;i++){
            sum+=coin[i];
            for(int j=i;j<n;j++){
                sum+=coin[j];
                if(sum==amount){
                    count++;
                }
            }
        }
        System.out.println(count);
    }
}
