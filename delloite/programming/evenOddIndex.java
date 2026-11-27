package delloite.programming;

public class evenOddIndex {
    public static void main(String[] args) {
        int[]arr={1,2,3,4,5,6};
        int evn=0;
        int odd=0;
        for(int i=0;i<arr.length;i++){
            if(i%2==0){
                evn+=arr[i];
            }
            else{
                odd+=arr[i];
            }
        }
        System.out.println(evn);
        System.out.println(odd);
    }
}
